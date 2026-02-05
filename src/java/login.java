import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/login")
public class login extends HttpServlet {

    private static final String DB_URL =
        "jdbc:mysql://maglev.proxy.rlwy.net:27532/railway?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "wBHpswXmbGfszRAKWCigejPfOsMbajPe";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // ✅ Context Path (CRITICAL for cloud)
        String cp = request.getContextPath();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Login</title>");

        out.println("<style>");
        out.println("body{font-family:'Segoe UI';margin:0;height:100vh;display:flex;justify-content:center;align-items:center;");
        out.println("background:linear-gradient(rgba(0,128,128,0.6),rgba(0,128,128,0.6));}");

        out.println(".navbar{display:flex;justify-content:space-around;align-items:center;");
        out.println("background:rgba(0,90,90,0.9);padding:14px 0;width:100%;position:fixed;top:0;}");

        out.println(".navbar a{color:#e0ffff;text-decoration:none;font-size:17px;font-weight:600;}");

        out.println(".login-container{background:rgba(255,255,255,0.85);width:480px;padding:45px;");
        out.println("border-radius:14px;box-shadow:0 15px 30px rgba(0,0,0,0.3);margin-top:80px;}");

        out.println(".login-container h1{font-size:38px;color:#006666;text-align:center;}");

        out.println(".input-group{margin-bottom:20px;}");
        out.println(".input-group label{font-weight:600;color:#004d4d;display:block;}");
        out.println(".input-group input{width:100%;padding:12px;border-radius:6px;border:1px solid #b2d8d8;}");

        out.println(".button-group button{width:100%;padding:14px;font-size:18px;font-weight:bold;");
        out.println("background:linear-gradient(135deg,#007f7f,#00b3b3);color:white;border:none;border-radius:8px;}");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        // ✅ NAVBAR (NO localhost)
        out.println("<div class='navbar'>");
        out.println("<a href='" + cp + "/home'>Home</a>");
        out.println("<a href='" + cp + "/about'>About Us</a>");
        out.println("<a href='" + cp + "/Product'>Product</a>");
        out.println("<a href='" + cp + "/login'>Login</a>");
        out.println("<a href='" + cp + "/Register'>Register</a>");
        out.println("</div>");

        // ✅ LOGIN FORM
        out.println("<div class='login-container'>");
        out.println("<h1>Login</h1>");
        out.println("<form action='" + cp + "/login' method='post'>");

        out.println("<div class='input-group'>");
        out.println("<label>Username</label>");
        out.println("<input type='text' name='username' required>");
        out.println("</div>");

        out.println("<div class='input-group'>");
        out.println("<label>Password</label>");
        out.println("<input type='password' name='password' required>");
        out.println("</div>");

        out.println("<div class='button-group'>");
        out.println("<button type='submit'>Login</button>");
        out.println("</div>");

        out.println("</form>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String cp = request.getContextPath();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            PreparedStatement ps =
                conn.prepareStatement("SELECT * FROM registration WHERE username=? AND password=?");

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                HttpSession session = request.getSession();
                session.setAttribute("username", username);

                // ✅ CLOUD SAFE REDIRECT
                response.sendRedirect(cp + "/Product");
            } else {
                response.getWriter().println("<script>alert('Invalid username or password');"
                        + "window.location='" + cp + "/login';</script>");
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3 style='color:red;'>Database Error</h3>");
        }
    }
}
