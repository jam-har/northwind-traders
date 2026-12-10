package com.pluralsight.data;

import com.pluralsight.models.Supplier;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SupplierDao {
    private final DataSource dataSource;

    public SupplierDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    public Supplier getById(int supplierId) {
        Supplier supplier = null;

        String sql = "SELECT SupplierID, CompanyName, ContactName, Country FROM Suppliers WHERE SupplierId = ? ";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, supplierId);

            try (ResultSet results = statement.executeQuery()) {
                while (results.next()) {
                    supplier = new Supplier(
                            results.getInt("SupplierID"),
                            results.getString("CompanyName"),
                            results.getString("ContactName"),
                            results.getString("Country"));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return supplier;
    }
}
