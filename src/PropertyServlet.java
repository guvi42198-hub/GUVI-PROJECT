import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/property")
public class PropertyServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/realestate";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "password";
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Property> properties = new ArrayList<>();
        String sql = "SELECT * FROM property";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Property p = new Property();
                p.setId(rs.getInt("id"));
                p.setTitle(rs.getString("title"));
                p.setPrice(rs.getDouble("price"));
                p.setLocation(rs.getString("location"));
                p.setType(rs.getString("type"));
                properties.add(p);
            }

        } catch (SQLException e) {
            throw new ServletException(e);
        }

        req.setAttribute("properties", properties);
        req.getRequestDispatcher("property-list.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        try (Connection con = getConnection()) {
            if ("add".equals(action)) {
                addProperty(req, con);
            } else if ("update".equals(action)) {
                updateProperty(req, con);
            } else if ("delete".equals(action)) {
                deleteProperty(req, con);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }

        resp.sendRedirect("property");
    }

    private void addProperty(HttpServletRequest req, Connection con) throws SQLException {
        String sql = "INSERT INTO property(title, price, location, type) VALUES(?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, req.getParameter("title"));
            ps.setDouble(2, Double.parseDouble(req.getParameter("price")));
            ps.setString(3, req.getParameter("location"));
            ps.setString(4, req.getParameter("type"));
            ps.executeUpdate();
        }
    }

    private void updateProperty(HttpServletRequest req, Connection con) throws SQLException {
        String sql = "UPDATE property SET title=?, price=?, location=?, type=? WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, req.getParameter("title"));
            ps.setDouble(2, Double.parseDouble(req.getParameter("price")));
            ps.setString(3, req.getParameter("location"));
            ps.setString(4, req.getParameter("type"));
            ps.setInt(5, Integer.parseInt(req.getParameter("id")));
            ps.executeUpdate();
        }
    }

    private void deleteProperty(HttpServletRequest req, Connection con) throws SQLException {
        String sql = "DELETE FROM property WHERE id=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, Integer.parseInt(req.getParameter("id")));
            ps.executeUpdate();
        }
    }
}
class Servlets {
    private int id;
    private String title;
    private double price;
    private String location;
    private String type;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
}