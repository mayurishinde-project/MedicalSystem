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

@WebServlet("/ConfirmOrder")
public class ConfirmOrder extends HttpServlet {

    private static final String DB_URL =
        "jdbc:mysql://maglev.proxy.rlwy.net:27532/railway?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD =
        "wBHpswXmbGfszRAKWCigejPfOsMbajPe";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");

        /* ===== DEPLOYMENT SAFE LOGIN CHECK ===== */
        if (username == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String address = request.getParameter("address");
        String contact = request.getParameter("contact");

        double totalPrice = 0.0;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            /* Fetch cart items */
            PreparedStatement cartPs = con.prepareStatement(
                "SELECT product_name, product_price FROM cart WHERE username=?");
            cartPs.setString(1, username);
            ResultSet rs = cartPs.executeQuery();

            /* Insert order details */
            PreparedStatement orderPs = con.prepareStatement(
                "INSERT INTO orders (username, name, email, address, contact, total_price) VALUES (?, ?, ?, ?, ?, ?)");
            orderPs.setString(1, username);
            orderPs.setString(2, name);
            orderPs.setString(3, email);
            orderPs.setString(4, address);
            orderPs.setString(5, contact);

            /* ================= HTML ================= */

            out.println("<html><head><title>Order Confirmation</title>");
            out.println("<style>");

            out.println("@import url('https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap');");

            out.println("body {");
            out.println("font-family: 'Roboto', Arial, sans-serif;");
            out.println("text-align: center;");
            out.println("background: linear-gradient(to right, #74ebd5, #acb6e5);");
            out.println("color: #333;");
            out.println("margin: 0;");
            out.println("padding: 0;");
            out.println("}");

            out.println(".container {");
            out.println("width: 60%;");
            out.println("margin: 50px auto;");
            out.println("padding: 30px;");
            out.println("border-radius: 15px;");
            out.println("background: rgba(255, 255, 255, 0.9);");
            out.println("box-shadow: 0 10px 25px rgba(0, 0, 0, 0.2);");
            out.println("transition: transform 0.3s, box-shadow 0.3s;");
            out.println("}");

            out.println(".container:hover {");
            out.println("transform: translateY(-5px);");
            out.println("box-shadow: 0 15px 30px rgba(0,0,0,0.3);");
            out.println("}");

            out.println("h2 {");
            out.println("color: #1d2951;");
            out.println("font-size: 36px;");
            out.println("font-weight: 700;");
            out.println("margin-bottom: 15px;");
            out.println("text-shadow: 1px 1px 3px rgba(0,0,0,0.2);");
            out.println("}");

            out.println("p {");
            out.println("font-size: 18px;");
            out.println("line-height: 1.6;");
            out.println("color: #555;");
            out.println("}");

            out.println(".btn {");
            out.println("display: inline-block;");
            out.println("background: linear-gradient(45deg, #002147, #1a75ff);");
            out.println("color: white;");
            out.println("padding: 14px 28px;");
            out.println("border: none;");
            out.println("cursor: pointer;");
            out.println("border-radius: 8px;");
            out.println("font-size: 18px;");
            out.println("font-weight: 500;");
            out.println("transition: all 0.3s ease;");
            out.println("text-decoration: none;");
            out.println("}");

            out.println(".btn:hover {");
            out.println("background: linear-gradient(45deg, #218838, #45d369);");
            out.println("transform: scale(1.1);");
            out.println("}");

            out.println("table {");
            out.println("width: 100%;");
            out.println("border-collapse: collapse;");
            out.println("margin-top: 25px;");
            out.println("border-radius: 10px;");
            out.println("overflow: hidden;");
            out.println("box-shadow: 0 8px 20px rgba(0,0,0,0.15);");
            out.println("background: #fff;");
            out.println("}");

            out.println("th, td {");
            out.println("padding: 15px;");
            out.println("text-align: left;");
            out.println("font-size: 16px;");
            out.println("}");

            out.println("th {");
            out.println("background: linear-gradient(to right, #5072a7, #1d2951);");
            out.println("color: #fff;");
            out.println("font-size: 18px;");
            out.println("}");

            out.println("td {");
            out.println("background: #f0f4f8;");
            out.println("transition: background 0.3s;");
            out.println("}");

            out.println("td:hover {");
            out.println("background: #e0e7ff;");
            out.println("}");

            out.println("h3 {");
            out.println("font-size: 24px;");
            out.println("color: #1d2951;");
            out.println("margin-top: 30px;");
            out.println("}");

            out.println("</style>");
            out.println("</head><body>");

            out.println("<div class='container'>");
            out.println("<h2>Payment Successful!!</h2>");
            out.println("<p>Your order has been placed successfully.</p>");

            out.println("<table>");
            out.println("<tr><th>Product</th><th>Price</th></tr>");

            while (rs.next()) {
                String productName = rs.getString("product_name");
                double price = rs.getDouble("product_price");
                totalPrice += price;
                out.println("<tr><td>" + productName + "</td><td>RS." + price + "</td></tr>");
            }

            orderPs.setDouble(6, totalPrice);
            orderPs.executeUpdate();

            /* Clear cart */
            PreparedStatement clearCartPs =
                con.prepareStatement("DELETE FROM cart WHERE username=?");
            clearCartPs.setString(1, username);
            clearCartPs.executeUpdate();

            out.println("</table>");
            out.println("<h3>Total Price: RS." + totalPrice + "</h3>");

            /* ===== DEPLOYMENT SAFE HOME LINK ===== */
            out.println("<a href='" + request.getContextPath() + "/home' class='btn'>Back to Home</a>");

            out.println("</div>");
            out.println("</body></html>");

            con.close();

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error processing order: " + e.getMessage() + "</p>");
        }
    }
}
