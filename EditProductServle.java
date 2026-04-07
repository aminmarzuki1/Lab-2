/*
 * Name: ABDUL MUHAIMIN BIN MARZUKI
 * Student ID: S77048
 * Course: PEMBANGUNAN APLIKASI BERASASKAN WEB
 * Date: 7/4/2026
 */

package com.lab.controller;

import com.lab.dao.ProductDAO;
import com.lab.model.Product;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/EditProductServlet")
public class EditProductServle extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet EditProductServle</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet EditProductServle at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            ProductDAO dao = new ProductDAO();
            Product p = dao.getAllProducts()
                           .stream()
                           .filter(prod -> prod.getId() == id)
                           .findFirst()
                           .orElse(null);

            out.println("<html><body>");
            out.println("<h2>Edit Product</h2>");

            out.println("<form action='UpdateProductServlet' method='POST'>");
            out.println("<input type='hidden' name='id' value='" + p.getId() + "'>");

            out.println("Name: <input type='text' name='name' value='" + p.getName() + "'><br><br>");
            out.println("Category: <input type='text' name='category' value='" + p.getCategory() + "'><br><br>");
            out.println("Price: <input type='text' name='price' value='" + p.getPrice() + "'><br><br>");
            out.println("Quantity: <input type='text' name='quantity' value='" + p.getQuantity() + "'><br><br>");

            out.println("<input type='submit' value='Update'>");
            out.println("</form>");

            out.println("</body></html>");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
    @Override
    public String getServletInfo() {
        return "Short description";
    }
}