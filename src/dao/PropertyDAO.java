import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PropertyDAO {

    public void insertProperty(Property p) {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO properties(id, location, area, type, detail) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, p.id);
            ps.setString(2, p.location);
            ps.setDouble(3, p.area);

            if (p instanceof ResidentialProperty rp) {
                ps.setString(4, "Residential");
                ps.setString(5, "Bedrooms=" + rp.calculatePrice());
            } else if (p instanceof CommercialProperty cp) {
                ps.setString(4, "Commercial");
                ps.setString(5, "Parking=" + cp.calculatePrice());
            }

            ps.executeUpdate();

            new DatabaseLogger().start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> fetchAll() {
        List<String> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM properties");

            while (rs.next()) {
                list.add(rs.getInt("id") + " — " + rs.getString("location"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
