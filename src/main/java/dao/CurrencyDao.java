package dao;

import datasource.MariaDbConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {

    public double getExchangeRate(String abbreviation) {
        double rate = -1;
        Connection conn = MariaDbConnection.getConnection();
        if (conn == null) return -1;

        try {
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT rate FROM CURRENCY WHERE abbreviation = ?");
            ps.setString(1, abbreviation);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                rate = rs.getDouble("rate");
            }

        } catch (SQLException e) {
            System.out.println("Error fetching exchange rate.");
            e.printStackTrace();
        }

        return rate;
    }

    public List<String> getAllCurrencyAbbreviations() {
        List<String> list = new ArrayList<>();
        Connection conn = MariaDbConnection.getConnection();
        if (conn == null) return list;

        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT abbreviation FROM CURRENCY");

            while (rs.next()) {
                list.add(rs.getString("abbreviation"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
