import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/about")
public class about extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>About Us - Medical Shop</title>");

        /* ================= CSS ================= */
        out.println("<style>");
        out.println("@import url('https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600;700&display=swap');");

        out.println("body{font-family:Poppins,sans-serif;margin:0;background:url('images/about.jpg') no-repeat center fixed;background-size:cover;}");

        out.println(".navbar{display:flex;justify-content:space-around;align-items:center;background:rgba(0,0,0,.6);padding:16px;position:fixed;width:100%;top:0;}");
        out.println(".navbar a{color:white;text-decoration:none;font-weight:500;position:relative;}");
        out.println(".navbar a::after{content:'';position:absolute;width:0;height:2px;bottom:-4px;left:0;background:#00ffd5;transition:.3s;}");
        out.println(".navbar a:hover::after{width:100%;}");

        out.println(".content{max-width:850px;margin:140px auto;padding:40px;background:rgba(255,255,255,.15);backdrop-filter:blur(15px);border-radius:20px;text-align:center;}");
        out.println(".content h1{font-size:42px;color:black;}");
        out.println(".content p{font-size:18px;color:#002147;line-height:1.8;}");

        out.println(".images{display:flex;justify-content:center;gap:25px;margin-top:30px;flex-wrap:wrap;}");
        out.println(".images img{width:260px;border-radius:16px;box-shadow:0 10px 25px rgba(0,0,0,.4);transition:.4s;}");
        out.println(".images img:hover{transform:scale(1.08);}");        
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        /* ================= NAVBAR ================= */
        out.println("<div class='navbar'>");
        out.println("<a href='home'>Home</a>");
        out.println("<a href='about'>About Us</a>");
        out.println("<a href='Product'>Product</a>");
        out.println("<a href='login'>Login</a>");
        out.println("<a href='Register'>Register</a>");
        out.println("</div>");

        /* ================= CONTENT ================= */
        out.println("<div class='content'>");
        out.println("<h1>About Our Medical Store</h1>");
        out.println("<p>We provide high-quality medicines, healthcare products, and expert advice to ensure your well-being. Customer trust and quality service are our top priorities.</p>");

        out.println("<div class='images'>");
        out.println("<img src='images/p1.webp'>");
        out.println("<img src='images/p2.png'>");
        out.println("</div>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
