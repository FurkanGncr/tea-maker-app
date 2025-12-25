package database;

import model.CupRecord;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * DatabaseManager - MySQL veritabanı işlemleri
 */
public class DatabaseManager {

    private static final String DB_URL;
    private static final String DB_USER;
    private static final String DB_PASSWORD;

    static {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("config/db.properties")) {
            props.load(fis);
        } catch (IOException e) {
            System.err.println("config/db.properties not found. Copy config/db.properties.example to config/db.properties and fill in your credentials.");
            throw new RuntimeException("Database configuration file missing.", e);
        }
        DB_URL = props.getProperty("DB_URL");
        DB_USER = props.getProperty("DB_USER");
        DB_PASSWORD = props.getProperty("DB_PASSWORD");
    }

    /**
     * Constructor - Veritabanı ve tablo oluşturur (yoksa)
     */
    public DatabaseManager() {
        try {
            // MySQL JDBC Driver'ı yükle
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Veritabanını oluştur (yoksa)
            createDatabase();

            // Tabloyu oluştur (yoksa)
            createTable();

        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }

    /**
     * Veritabanı oluşturur (yoksa)
     */
    private void createDatabase() {
        // Strip the database name from the URL to connect without specifying a DB
        String createDbUrl = DB_URL.replaceAll("/[^/]*$", "/");

        try (Connection conn = DriverManager.getConnection(createDbUrl, DB_USER, DB_PASSWORD);
             Statement stmt = conn.createStatement()) {

            String sql = "CREATE DATABASE IF NOT EXISTS teaMakerDB";
            stmt.executeUpdate(sql);
            System.out.println("Database 'teaMakerDB' is ready.");

        } catch (SQLException e) {
            System.err.println("Error creating database!");
            e.printStackTrace();
        }
    }

    /**
     * cup_records tablosunu oluşturur (yoksa)
     */
    private void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS cup_records (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "cups_count INT NOT NULL," +
                "record_date DATE NOT NULL" +
                ")";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("Table 'cup_records' is ready.");

        } catch (SQLException e) {
            System.err.println("Error creating table!");
            e.printStackTrace();
        }
    }

    /**
     * Veritabanı bağlantısı döndürür
     */
    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    /**
     * Yeni fincan kaydı ekler
     */
    public boolean insertCupRecord(int cupsCount, LocalDate date) {
        String sql = "INSERT INTO cup_records (cups_count, record_date) VALUES (?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, cupsCount);
            pstmt.setDate(2, Date.valueOf(date));

            int rowsAffected = pstmt.executeUpdate();
            System.out.println("Inserted " + cupsCount + " cups on " + date);
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error inserting cup record!");
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Bu ayki toplam fincan sayısını döndürür
     */
    public int getTotalCupsThisMonth() {
        String sql = "SELECT SUM(cups_count) AS total " +
                "FROM cup_records " +
                "WHERE MONTH(record_date) = MONTH(CURDATE()) " +
                "AND YEAR(record_date) = YEAR(CURDATE())";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (SQLException e) {
            System.err.println("Error getting total cups this month!");
            e.printStackTrace();
        }

        return 0;
    }

    /**
     * Bugünkü toplam fincan sayısını döndürür
     */
    public int getTotalCupsToday() {
        String sql = "SELECT SUM(cups_count) AS total " +
                "FROM cup_records " +
                "WHERE record_date = CURDATE()";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (SQLException e) {
            System.err.println("Error getting total cups today!");
            e.printStackTrace();
        }

        return 0;
    }

    /**
     * Tüm kayıtları getirir
     */
    public List<CupRecord> getAllRecords() {
        List<CupRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM cup_records ORDER BY record_date DESC";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int cupsCount = rs.getInt("cups_count");
                LocalDate date = rs.getDate("record_date").toLocalDate();

                records.add(new CupRecord(id, cupsCount, date));
            }

        } catch (SQLException e) {
            System.err.println("Error getting all records!");
            e.printStackTrace();
        }

        return records;
    }
}