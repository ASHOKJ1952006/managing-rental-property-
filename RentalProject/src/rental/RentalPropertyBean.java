package rental;

public class RentalPropertyBean {
    private int propertyId;
    private String city;
    private String propertyType;
    private double rent;
    
    public RentalPropertyBean(int propertyId, String city, String propertyType, double rent) {
        this.propertyId = propertyId;
        this.city = city;
        this.propertyType = propertyType;
        this.rent = rent;
    }
    
    // Getters
    public int getPropertyId() { return propertyId; }
    public String getCity() { return city; }
    public String getPropertyType() { return propertyType; }
    public double getRent() { return rent; }
    
    // Setters
    public void setPropertyId(int propertyId) { this.propertyId = propertyId; }
    public void setCity(String city) { this.city = city; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }
    public void setRent(double rent) { this.rent = rent; }
}