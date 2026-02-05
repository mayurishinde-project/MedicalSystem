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

@WebServlet("/placeorder")
public class placeorder extends HttpServlet {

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

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = "";
        String email = "";
        String address = "";
        String contact = "";
        double totalPrice = 0.0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            /* Fetch user details */
            PreparedStatement ps = con.prepareStatement(
                "SELECT fullname, email FROM registration WHERE username=?");
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                name = rs.getString("fullname");
                email = rs.getString("email");
            }

            /* Calculate total price */
            PreparedStatement cartPs = con.prepareStatement(
                "SELECT SUM(product_price) AS total FROM cart WHERE username=?");
            cartPs.setString(1, username);
            ResultSet cartRs = cartPs.executeQuery();

            if (cartRs.next()) {
                totalPrice = cartRs.getDouble("total");
            }

            con.close();

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error fetching details: " + e.getMessage() + "</p>");
        }

        /* ================= HTML ================= */

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Place Order</title>");
        out.println("<style>");

        /* ===== BODY ===== */
        out.println("body {");
        out.println("font-family: 'Segoe UI', Arial, sans-serif;");
        out.println("margin: 0;");
        out.println("padding: 0;");
        out.println("min-height: 100vh;");
        out.println("display: flex;");
        out.println("justify-content: center;");
        out.println("align-items: center;");
        out.println("background: linear-gradient(rgba(0,120,120,0.55), rgba(0,120,120,0.55)), url('./images/place.png');");
        out.println("background-size: cover;");
        out.println("background-position: center;");
        out.println("}");

        /* ===== CONTAINER ===== */
        out.println(".container {");
        out.println("width: 100%;");
        out.println("max-width: 550px;");
        out.println("background: rgba(255,255,255,0.88);");
        out.println("backdrop-filter: blur(12px);");
        out.println("padding: 35px;");
        out.println("border-radius: 18px;");
        out.println("box-shadow: 0 20px 40px rgba(0,0,0,0.35);");
        out.println("text-align: left;");
        out.println("animation: fadeIn 0.7s ease;");
        out.println("}");

        /* ===== TITLE ===== */
        out.println(".container h2 {");
        out.println("text-align: center;");
        out.println("color: #004d4d;");
        out.println("font-size: 28px;");
        out.println("margin-bottom: 25px;");
        out.println("font-weight: bold;");
        out.println("}");

        /* ===== INPUTS ===== */
        out.println("input, textarea {");
        out.println("width: 100%;");
        out.println("padding: 14px;");
        out.println("margin: 12px 0;");
        out.println("border: 1px solid #b2d8d8;");
        out.println("border-radius: 8px;");
        out.println("font-size: 16px;");
        out.println("transition: all 0.3s ease;");
        out.println("background-color: #f9ffff;");
        out.println("}");

        out.println("input:focus, textarea:focus {");
        out.println("border-color: #00a8a8;");
        out.println("box-shadow: 0 0 10px rgba(0,168,168,0.5);");
        out.println("outline: none;");
        out.println("background-color: #ffffff;");
        out.println("}");

        /* ===== BUTTON ===== */
        out.println(".btn {");
        out.println("width: 100%;");
        out.println("margin-top: 20px;");
        out.println("background: linear-gradient(135deg, #004aad, #007bff);");
        out.println("color: white;");
        out.println("border: none;");
        out.println("padding: 14px;");
        out.println("cursor: pointer;");
        out.println("border-radius: 30px;");
        out.println("font-size: 18px;");
        out.println("font-weight: bold;");
        out.println("transition: all 0.3s ease;");
        out.println("}");

        out.println(".btn:hover {");
        out.println("transform: translateY(-3px);");
        out.println("box-shadow: 0 10px 22px rgba(0,0,0,0.35);");
        out.println("background: linear-gradient(135deg, #007bff, #004aad);");
        out.println("}");

        out.println(".btn:active {");
        out.println("transform: scale(0.96);");
        out.println("box-shadow: inset 0 4px 8px rgba(0,0,0,0.3);");
        out.println("}");

        out.println("@keyframes fadeIn {");
        out.println("from { opacity: 0; transform: translateY(20px); }");
        out.println("to { opacity: 1; transform: translateY(0); }");
        out.println("}");

        out.println("</style>");
        out.println("</head>");
        out.println("<body>");

        out.println("<div class='container'>");
        out.println("<h2>Place Your Order</h2>");

        /* ===== DEPLOYMENT SAFE FORM ACTION ===== */
        out.println("<form action='" + request.getContextPath() + "/ConfirmOrder' method='get'>");

        out.println("<label>Name</label>");
        out.println("<input type='text' name='name' value='" + name + "' readonly>");

        out.println("<label>Email</label>");
        out.println("<input type='email' name='email' value='" + email + "' readonly>");

        out.println("<label>Address</label>");
        out.println("<textarea name='address' required>" + address + "</textarea>");

        out.println("<label>Contact Number</label>");
        out.println("<input type='text' name='contact' value='" + contact + "' required>");

        out.println("<h3>Total Price: Rs." + totalPrice + "</h3>");

        out.println("<button class='btn' type='submit'>Proceed to Payment</button>");
        out.println("</form>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
