package rental.service;

import rental.RentalPropertyBean;
import rental.InvalidCityException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RentalPropertyService {
    private static final Set<String> VALID_CITIES =
        new HashSet<>(Arrays.asList("CHENNAI", "COIMBATORE", "ERODE"));

    public String addProperty(RentalPropertyBean bean) throws InvalidCityException {
        if (bean == null) {
            throw new IllegalArgumentException("Property bean cannot be null");
        }

        String city = bean.getCity();
        if (city == null || !VALID_CITIES.contains(city.trim().toUpperCase())) {
            throw new InvalidCityException();
        }

        String insertSQL = "INSERT INTO properties(propertyId, city, propertyType, rent) VALUES(?, ?, ?, ?)";

        try (Connection conn = DBUtil.getDBConnection();
             PreparedStatement ps = conn.prepareStatement(insertSQL)) {

            ps.setInt(1, bean.getPropertyId());
            ps.setString(2, bean.getCity());
            ps.setString(3, bean.getPropertyType());
            ps.setDouble(4, bean.getRent());

            ps.executeUpdate();
            return "Property Added Successfully";
        } catch (SQLException e) {
            e.printStackTrace();
            return "Database Error: " + e.getMessage();
        }
    }
}
