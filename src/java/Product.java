import java.io.IOException; 
import java.io.PrintWriter; 
import java.sql.Connection; 
import java.sql.DriverManager; 
import java.sql.ResultSet; 
import java.sql.Statement; 
import javax.servlet.ServletException; 
import javax.servlet.annotation.WebServlet; 
import javax.servlet.http.HttpServlet; 
import javax.servlet.http.HttpServletRequest; 
import javax.servlet.http.HttpServletResponse; 

@WebServlet("/Product") 
public class Product extends HttpServlet {

    private static final String DB_URL =
        "jdbc:mysql://maglev.proxy.rlwy.net:27532/railway?useSSL=false&serverTimezone=UTC"; 
    private static final String DB_USER = "root"; 
    private static final String DB_PASSWORD = "wBHpswXmbGfszRAKWCigejPfOsMbajPe"; 

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html"); 
        PrintWriter out = response.getWriter(); 

        // ✅ REQUIRED for Render & Railway
        String cp = request.getContextPath();

        out.println("<!DOCTYPE html>"); 
        out.println("<html lang='en'>"); 
        out.println("<head>"); 
        out.println("<meta charset='UTF-8'>"); 
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>"); 
        out.println("<title>Medical Shop - Products</title>"); 

        out.println("<style>");
        out.println("body { font-family: 'Segoe UI', Arial, sans-serif; margin:0; padding:0;");
        out.println("background: linear-gradient(135deg, #e0f2f1, #f1f8f8); min-height:100vh; }");

        out.println(".navbar { display:flex; justify-content:space-around; align-items:center;");
        out.println("background: linear-gradient(90deg,#00695c,#00897b); padding:16px;");
        out.println("position:fixed; width:100%; top:0; left:0; z-index:100;");
        out.println("box-shadow:0 4px 15px rgba(0,0,0,0.3); }");

        out.println(".navbar a { color:#e0ffff; text-decoration:none; padding:12px 22px;");
        out.println("font-size:16px; font-weight:600; border-radius:8px;");
        out.println("transition:0.3s; }");

        out.println(".navbar a:hover { background:rgba(255,255,255,0.2); transform:translateY(-2px); }");

        out.println(".container { text-align:center; margin-top:110px; padding:20px; color:#004d40; }");
        out.println(".container h1 { font-size:34px; font-family:'Times New Roman'; color:#00695c; }");

        out.println(".product-grid { display:grid; grid-template-columns:repeat(auto-fit,minmax(260px,1fr));");
        out.println("gap:25px; padding:25px; }");

        out.println(".product-card { background:#fff; padding:18px; border-radius:16px;");
        out.println("box-shadow:0 10px 25px rgba(0,0,0,0.15); transition:0.35s; }");

        out.println(".product-card:hover { transform:translateY(-8px); box-shadow:0 18px 35px rgba(0,0,0,0.25); }");

        out.println(".product-card img { width:100%; height:200px; object-fit:cover; border-radius:12px; }");

        out.println(".price { font-weight:bold; font-size:18px; color:#2e7d32; }");

        out.println(".add { padding:12px 24px; background:linear-gradient(135deg,#00796b,#26a69a);");
        out.println("color:white; border:none; border-radius:30px; cursor:pointer; }");

        out.println(".add:hover { transform:scale(1.05); }");
        out.println("</style>");

        out.println("</head>"); 
        out.println("<body>"); 

        // ✅ NAVBAR (DEPLOYMENT SAFE)
        out.println("<div class='navbar'>"); 
        out.println("<a href='" + cp + "/home'>Home</a>"); 
        out.println("<a href='" + cp + "/about'>About Us</a>"); 
        out.println("<a href='" + cp + "/Product'>Product</a>"); 
        out.println("<a href='" + cp + "/login'>Login</a>"); 
        out.println("<a href='" + cp + "/Register'>Register</a>"); 
        out.println("<a href='" + cp + "/order'>Order</a>");
        out.println("</div>"); 

        out.println("<div class='container'>"); 
        out.println("<h1>Our Products</h1>"); 
        out.println("<div class='product-grid'>"); 

        try { 
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD); 
            Statement stmt = con.createStatement(); 
            ResultSet rs = stmt.executeQuery(
                "SELECT name, description, price, image FROM products"); 

            while (rs.next()) { 
                out.println("<div class='product-card'>"); 
                out.println("<img src='" + rs.getString("image") + "'>");
                out.println("<h2>" + rs.getString("name") + "</h2>");
                out.println("<p>" + rs.getString("description") + "</p>");
                out.println("<p class='price'>" + rs.getString("price") + " rs</p>");
                out.println("<form action='" + cp + "/AddToCart' method='get'>");
                out.println("<input type='hidden' name='productName' value='" + rs.getString("name") + "'>");
                out.println("<input type='hidden' name='price' value='" + rs.getString("price") + "'>");
                out.println("<button class='add'>Add To Cart</button>");
                out.println("</form>");
                out.println("</div>");
            }
            con.close();
        } catch (Exception e) {
            out.println("<p style='color:red'>Error: " + e.getMessage() + "</p>");
        }

        out.println("</div></div>");
        out.println("</body></html>");
    }
}
