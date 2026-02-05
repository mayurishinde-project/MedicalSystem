package com.medicalshop.servlet;   // ✅ REQUIRED FOR DEPLOYMENT

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/order")
public class order extends HttpServlet {   // ✅ CLASS NAME FIX

    private static final String DB_URL =
        "jdbc:mysql://maglev.proxy.rlwy.net:27532/railway?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "wBHpswXmbGfszRAKWCigejPfOsMbajPe";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false); // ✅ SESSION FIX
        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect(request.getContextPath() + "/login"); // ✅ PATH FIX
            return;
        }

        String username = (String) session.getAttribute("username");
        String ctx = request.getContextPath(); // ✅ CONTEXT PATH

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        /* ===== HTML (UNCHANGED) ===== */
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Your Cart</title>");
        out.println("<style>");
        // 🔹 YOUR FULL CSS – NOT TOUCHED
        out.println("body{font-family:'Segoe UI',Arial,sans-serif;margin:0;padding:0;background:linear-gradient(135deg,#e0f7fa,#f1fefe);text-align:center;min-height:100vh;}");
        out.println(".navbar{display:flex;justify-content:space-around;align-items:center;background:linear-gradient(90deg,#006064,#00838f);padding:16px;position:fixed;width:100%;top:0;z-index:100;}");
        out.println(".navbar a{color:#e0ffff;text-decoration:none;padding:12px 22px;font-weight:600;}");
        out.println(".container{margin-top:110px;padding:25px;color:#004d40;}");
        out.println(".cart-table{width:85%;margin:auto;border-collapse:collapse;background:#fff;}");
        out.println(".cart-table th{background:#00796b;color:white;padding:14px;}");
        out.println(".cart-table td{padding:14px;}");
        out.println(".btn{padding:10px 18px;border:none;border-radius:25px;cursor:pointer;}");
        out.println(".remove{background:#e53935;color:white;}");
        out.println(".update{background:#ff9800;color:white;}");
        out.println(".place-order{background:#43a047;color:white;font-size:16px;padding:12px 28px;}");
        out.println(".continue{display:inline-block;margin-top:25px;background:#1e88e5;color:white;padding:12px 26px;border-radius:30px;}");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        /* ===== NAVBAR (PATH FIXED) ===== */
        out.println("<div class='navbar'>");
        out.println("<a href='" + ctx + "/home'>Home</a>");
        out.println("<a href='" + ctx + "/about'>About Us</a>");
        out.println("<a href='" + ctx + "/Product'>Product</a>");
        out.println("<a href='" + ctx + "/login'>Login</a>");
        out.println("<a href='" + ctx + "/Register'>Register</a>");
        out.println("<a href='" + ctx + "/order'>Order</a>");
        out.println("</div>");

        out.println("<div class='container'>");
        out.println("<h1>Your Cart</h1>");

        double totalPrice = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            PreparedStatement ps = con.prepareStatement(
                "SELECT id, product_name, product_price, quantity FROM cart WHERE username=?");
            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            out.println("<table class='cart-table'>");
            out.println("<tr><th>Product Name</th><th>Price</th><th>Quantity</th><th>Remove</th></tr>");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("product_name");
                double price = rs.getDouble("product_price");
                int qty = rs.getInt("quantity");

                totalPrice += price * qty;

                out.println("<tr>");
                out.println("<td>" + name + "</td>");
                out.println("<td>" + price + "</td>");
                out.println("<td>");
                out.println("<form action='" + ctx + "/update' method='get'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<input type='number' name='quantity' value='" + qty + "' min='1'>");
                out.println("<button class='btn update'>Update</button>");
                out.println("</form>");
                out.println("</td>");
                out.println("<td>");
                out.println("<form action='" + ctx + "/Remove' method='get'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<button class='btn remove'>Remove</button>");
                out.println("</form>");
                out.println("</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            con.close();

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error loading cart: " + e.getMessage() + "</p>");
        }

        out.println("<p class='total'>Total: " + totalPrice + " Rs</p>");
        out.println("<form action='" + ctx + "/placeorder' method='get'>");
        out.println("<button class='btn place-order'>Confirm Order</button>");
        out.println("</form>");
        out.println("<a href='" + ctx + "/Product' class='continue'>Continue Shopping</a>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
