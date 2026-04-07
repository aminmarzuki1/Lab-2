/*
 * Name: ABDUL MUHAIMIN BIN MARZUKI
 * Student ID: S77048
 * Course: PEMBANGUNAN APLIKASI BERASASKAN WEB
 * Date: 7/4/2026
 */

//Servlet AccountServle
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AccountServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet AccountServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet AccountServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse
    response) throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Mengambil semula parameter dari borang HTML asal
        String username = request.getParameter("username");
        
        // Mengambil data yang dikongsi oleh LoginServlet
        String accountType = (String) request.getAttribute("accountType");
        String email = (String) request.getAttribute("email");
        
        out.println("<html><body>");
        out.println("<h2>Account Information</h2>");
        out.println("<hr>");
        out.println("<p><strong>Welcome, " + username + "!</strong></p>");
        out.println("<p><b>Email:</b> " + email + "</p>");
        out.println("<p><b>Account Type:</b> " + accountType + "</p>");
        out.println("<br>");
        out.println("<a href='login.html'>Logout</a>");
        out.println("</body></html>");
    }
    @Override
    public String getServletInfo() {
        return "Short description";
    }
}