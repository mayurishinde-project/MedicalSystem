import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/update")
public class update extends HttpServlet {

    private static final String DB_URL =
        "jdbc:mysql://maglev.proxy.rlwy.net:27532/railway?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "wBHpswXmbGfszRAKWCigejPfOsMbajPe";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int cartId = Integer.parseInt(request.getParameter("id"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            PreparedStatement ps =
                con.prepareStatement("UPDATE cart SET quantity=? WHERE id=?");
            ps.setInt(1, quantity);
            ps.setInt(2, cartId);

            int rowsUpdated = ps.executeUpdate();
            con.close();

            if (rowsUpdated > 0) {
                // Cloud-safe redirect
                response.sendRedirect("order");
            } else {
                response.getWriter().println("Failed to update cart quantity.");
            }

        } catch (Exception e) {
            response.getWriter().println("Error updating cart: " + e.getMessage());
        }
    }
}
