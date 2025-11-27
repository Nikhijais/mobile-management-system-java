package mobile;

import java.sql.*;

public class MobileInventoryManager {

    private static final String URL = "jdbc:mysql://localhost:3306/mobile_shop";
    private static final String USER = "root";
    private static final String PASSWORD = "Nikhil##2004"; // <-- change if needed

    public MobileInventoryManager() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // -------------------- ADD MOBILE --------------------
    public void addMobile(Mobile mobile) {
        String sql = "INSERT INTO mobiles (id, name, price, quantity) VALUES (?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, mobile.getId());
            ps.setString(2, mobile.getName());
            ps.setDouble(3, mobile.getPrice());
            ps.setInt(4, mobile.getQuantity());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("📱 Mobile added successfully!");
            } else {
                System.out.println("⚠ Failed to add mobile.");
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("⚠ Mobile with this ID already exists!");
        } catch (SQLException e) {
            System.out.println("❌ Error while adding mobile.");
            e.printStackTrace();
        }
    }

    // -------------------- SELL MOBILE --------------------
    public void sellMobile(int id, int quantity) {
        String selectSql = "SELECT price, quantity FROM mobiles WHERE id = ?";
        String updateSql = "UPDATE mobiles SET quantity = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement psSelect = conn.prepareStatement(selectSql)) {

            psSelect.setInt(1, id);
            ResultSet rs = psSelect.executeQuery();

            if (!rs.next()) {
                System.out.println("⚠ Mobile not found!");
                return;
            }

            double price = rs.getDouble("price");
            int currentQty = rs.getInt("quantity");

            if (currentQty < quantity) {
                System.out.println("⚠ Not enough stock! Available: " + currentQty);
                return;
            }

            int newQty = currentQty - quantity;
            double totalAmount = price * quantity;

            try (PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {
                psUpdate.setInt(1, newQty);
                psUpdate.setInt(2, id);
                psUpdate.executeUpdate();
            }

            System.out.println("🛒 Sale successful!");
            System.out.println("Quantity sold: " + quantity);
            System.out.println("Total amount: Rs." + totalAmount);

        } catch (SQLException e) {
            System.out.println("❌ Error while selling mobile.");
            e.printStackTrace();
        }
    }

    // -------------------- RETURN MOBILE (adds 1 piece back) --------------------
    public void returnMobile(int id) {
        String updateSql = "UPDATE mobiles SET quantity = quantity + 1 WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {

            psUpdate.setInt(1, id);
            int rows = psUpdate.executeUpdate();

            if (rows > 0) {
                System.out.println("📦 Mobile returned & stock updated!");
            } else {
                System.out.println("⚠ Mobile not found!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error while returning mobile.");
            e.printStackTrace();
        }
    }

    // -------------------- RESTOCK MOBILE (add custom quantity) --------------------
    public void restockMobile(int restockId, int restockQty) {
        String selectSql = "SELECT quantity FROM mobiles WHERE id = ?";
        String updateSql = "UPDATE mobiles SET quantity = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement psSelect = conn.prepareStatement(selectSql)) {

            psSelect.setInt(1, restockId);
            ResultSet rs = psSelect.executeQuery();

            if (!rs.next()) {
                System.out.println("⚠ Mobile not found!");
                return;
            }

            int currentQty = rs.getInt("quantity");
            int newQty = currentQty + restockQty;

            try (PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {
                psUpdate.setInt(1, newQty);
                psUpdate.setInt(2, restockId);
                psUpdate.executeUpdate();
            }

            System.out.println("📦 Mobile restocked successfully!");
            System.out.println("Old Quantity: " + currentQty);
            System.out.println("Added: " + restockQty);
            System.out.println("New Quantity: " + newQty);

        } catch (SQLException e) {
            System.out.println("❌ Error while restocking mobile.");
            e.printStackTrace();
        }
    }

    // -------------------- SEARCH MOBILE --------------------
    public void searchMobile(int id) {
        String sql = "SELECT * FROM mobiles WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Mobile m = new Mobile(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                );
                System.out.println("🔍 Mobile Found:");
                System.out.println(m);
            } else {
                System.out.println("⚠ Mobile not found!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error while searching mobile.");
            e.printStackTrace();
        }
    }

    // -------------------- SHOW ALL MOBILES --------------------
    public void showAllMobiles() {
        String sql = "SELECT * FROM mobiles";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean any = false;
            System.out.println("\n📋 Available Mobiles:");

            while (rs.next()) {
                any = true;
                Mobile m = new Mobile(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                );
                System.out.println(m);
            }

            if (!any) {
                System.out.println("📭 No mobiles found in database!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error while fetching mobiles.");
            e.printStackTrace();
        }
    }

    // -------------------- DELETE MOBILE --------------------
    public void deleteMobile(int id) {
        String sql = "DELETE FROM mobiles WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("🗑 Mobile deleted successfully!");
            } else {
                System.out.println("⚠ Mobile not found!");
            }

        } catch (SQLException e) {
            System.out.println("❌ Error while deleting mobile.");
            e.printStackTrace();
        }
    }
}
