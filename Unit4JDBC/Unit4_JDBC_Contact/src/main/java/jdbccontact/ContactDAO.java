package jdbccontact;

import java.sql.*;

public class ContactDAO {

    // CREATE
    public void addContact(Contact c) {

        String sql =
                "INSERT INTO contacts(name,email,mobile) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getMobile());

            ps.executeUpdate();

            System.out.println("Contact added successfully");

        } catch (SQLException e) {
            System.out.println("Error: Duplicate email or mobile!");
        }
    }

    // READ
    public void getContacts() {

        String sql = "SELECT * FROM contacts";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nCONTACT LIST:");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("email") + " | " +
                                rs.getString("mobile")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateContact(int id, Contact c) {

        String sql =
                "UPDATE contacts SET name=?, email=?, mobile=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getMobile());
            ps.setInt(4, id);

            ps.executeUpdate();

            System.out.println("Contact updated");

        } catch (SQLException e) {
            System.out.println("Update failed (duplicate email/mobile?)");
        }
    }

    // DELETE
    public void deleteContact(int id) {

        String sql = "DELETE FROM contacts WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Contact deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}