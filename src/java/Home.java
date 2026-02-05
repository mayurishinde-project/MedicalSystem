import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class Home extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

       
        String cp = request.getContextPath();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>Medical Shop System - Home</title>");

        out.println("<style>");
        out.println("@import url('https://fonts.googleapis.com/css2?family=Roboto:wght@400;500;700&display=swap');");
        out.println("@import url('https://fonts.googleapis.com/css2?family=Playfair+Display:wght@700&display=swap');");

        out.println("body {");
        out.println("font-family: 'Roboto', sans-serif;");
        out.println("margin: 0;");
        out.println("padding: 0;");
        out.println("background: url('" + cp + "/images/medicine1.jpg') no-repeat center center fixed;");
        out.println("background-size: cover;");
        out.println("display: flex;");
        out.println("justify-content: center;");
        out.println("align-items: center;");
        out.println("flex-direction: column;");
        out.println("height: 100vh;");
        out.println("color: #fff;");
        out.println("overflow-x: hidden;");
        out.println("}");

        out.println(".navbar {");
        out.println("display: flex;");
        out.println("justify-content: space-around;");
        out.println("background: rgba(0, 0, 0, 0.6);");
        out.println("backdrop-filter: blur(10px);");
        out.println("padding: 15px 50px;");
        out.println("width: 100%;");
        out.println("position: fixed;");
        out.println("top: 0;");
        out.println("left: 0;");
        out.println("z-index: 100;");
        out.println("}");

        out.println(".navbar a {");
        out.println("color: white;");
        out.println("text-decoration: none;");
        out.println("padding: 14px 20px;");
        out.println("font-size: 16px;");
        out.println("}");

        out.println(".content {");
        out.println("text-align: center;");
        out.println("margin-top: 140px;");
        out.println("padding: 40px;");
        out.println("background: rgba(255,255,255,0.1);");
        out.println("border-radius: 20px;");
        out.println("}");

        out.println(".content h1 {");
        out.println("font-family: 'Playfair Display', serif;");
        out.println("font-size: 64px;");
        out.println("color: black;");
        out.println("}");

        out.println(".content p {");
        out.println("font-size: 26px;");
        out.println("color: #003153;");
        out.println("}");

        out.println(".button-container a {");
        out.println("padding: 15px 30px;");
        out.println("margin: 10px;");
        out.println("background: linear-gradient(45deg, #00ffcc, #004242);");
        out.println("color: white;");
        out.println("text-decoration: none;");
        out.println("border-radius: 10px;");
        out.println("font-size: 18px;");
        out.println("}");

        out.println(".image-container img {");
        out.println("max-width: 60%;");
        out.println("border-radius: 20px;");
        out.println("margin-top: 30px;");
        out.println("}");

        out.println("</style>");
        out.println("</head>");

        out.println("<body>");

        // ✅ NAVBAR (NO localhost, NO hardcoding)
        out.println("<div class='navbar'>");
        out.println("<a href='" + cp + "/home'>Home</a>");
        out.println("<a href='" + cp + "/about'>About Us</a>");
        out.println("<a href='" + cp + "/Product'>Product</a>");
        out.println("<a href='" + cp + "/login'>Login</a>");
        out.println("<a href='" + cp + "/Register'>Register</a>");
        out.println("</div>");

        out.println("<div class='content'>");
        out.println("<h1>Welcome to the Medical Shop</h1>");
        out.println("<p>Your one-stop destination for all medical supplies.</p>");

        out.println("<div class='button-container'>");
        out.println("<a href='" + cp + "/login'>Login</a>");
        out.println("<a href='" + cp + "/Register'>Register</a>");
        out.println("</div>");

        out.println("<div class='image-container'>");
        out.println("<img src='" + cp + "/images/home.jpg'>");
        out.println("</div>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
