import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Register")
public class Register extends HttpServlet {

    private static final String DB_URL =
        "jdbc:mysql://maglev.proxy.rlwy.net:27532/railway?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "wBHpswXmbGfszRAKWCigejPfOsMbajPe";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // ✅ Context path for cloud
        String cp = request.getContextPath();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Register - Medical Shop</title>");

        out.println("<style>");
        out.println("body{font-family:'Segoe UI';margin:0;");
        out.println("background:linear-gradient(rgba(0,128,128,0.55),rgba(0,128,128,0.55)),");
        out.println("url('" + cp + "/images/register.jpg');background-size:cover;}");

        out.println(".navbar{display:flex;justify-content:space-around;align-items:center;");
        out.println("background:rgba(0,90,90,0.9);padding:14px 0;position:fixed;top:0;width:100%;}");

        out.println(".navbar a{color:#e0ffff;text-decoration:none;font-weight:600;font-size:17px;}");

        out.println(".container{max-width:600px;margin:140px auto;");
        out.println("background:rgba(255,255,255,0.85);padding:35px;border-radius:16px;}");

        out.println(".registration h1{text-align:center;color:#006666;font-size:30px;}");

        out.println(".input-group{display:flex;margin-bottom:18px;}");
        out.println(".input-group label{width:160px;font-weight:600;color:#004d4d;}");
        out.println(".input-group input{flex:1;padding:12px;border-radius:6px;border:1px solid #b2d8d8;}");

        out.println(".button-group{text-align:center;margin-top:25px;}");
        out.println(".button-group button{background:linear-gradient(135deg,#007f7f,#00b3b3);");
        out.println("color:white;border:none;padding:14px 30px;font-size:18px;border-radius:8px;}");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        // ✅ NAVBAR
        out.println("<div class='navbar'>");
        out.println("<a href='" + cp + "/home'>Home</a>");
        out.println("<a href='" + cp + "/about'>About Us</a>");
        out.println("<a href='" + cp + "/Product'>Product</a>");
        out.println("<a href='" + cp + "/login'>Login</a>");
        out.println("<a href='" + cp + "/Register'>Register</a>");
        out.println("</div>");

        // ✅ REGISTER FORM
        out.println("<div class='container'>");
        out.println("<div class='registration'>");
        out.println("<h1>Register Form</h1>");

        out.println("<form action='" + cp + "/Register' method='post'>");

        out.println("<div class='input-group'><label>Full Name:</label>");
        out.println("<input type='text' name='name' required></div>");

        out.println("<div class='input-group'><label>Username:</label>");
        out.println("<input type='text' name='username' required></div>");

        out.println("<div class='input-group'><label>Email:</label>");
        out.println("<input type='email' name='email' required></div>");

        out.println("<div class='input-group'><label>Password:</label>");
        out.println("<input type='password' name='password' required></div>");

        out.println("<div class='input-group'><label>Confirm Password:</label>");
        out.println("<input type='password' name='confirmPassword' required></div>");

        out.println("<div class='button-group'><button type='submit'>Submit</button></div>");
        out.println("</form>");

        out.println("</div>");
        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cp = request.getContextPath();
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (!password.equals(confirmPassword)) {
            out.println("<script>alert('Passwords do not match');"
                    + "window.location='" + cp + "/Register';</script>");
            return;
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO registration (fullname, username, email, password, confirmpassword) VALUES (?,?,?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, username);
            ps.setString(3, email);
            ps.setString(4, password);
            ps.setString(5, confirmPassword);

            ps.executeUpdate();

            ps.close();
            conn.close();

            // ✅ CLOUD SAFE REDIRECT
            out.println("<script>alert('Registration successful! Please login.');"
                    + "window.location='" + cp + "/login';</script>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<script>alert('Database error');"
                    + "window.location='" + cp + "/Register';</script>");
        }
    }
}
