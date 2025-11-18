package models;

/**
 * Doctor class represents a doctor in the clinic
 * Stores doctor's personal and professional information
 */
public class Doctor {
    private String id;
    private String name;
    private String phone;
    private String specialization;
    
    /**
     * Constructor to create a new Doctor
     * @param id Unique doctor identifier
     * @param name Doctor's full name
     * @param phone Contact phone number
     * @param specialization Medical specialization
     */
    public Doctor(String id, String name, String phone, String specialization) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.specialization = specialization;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getSpecialization() {
        return specialization;
    }
    
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    
    /**
     * Converts doctor object to string format for file storage
     * @return Comma-separated string of doctor attributes
     */
    @Override
    public String toString() {
        return id + "," + name + "," + phone + "," + specialization;
    }
    
    /**
     * Creates a Doctor object from a comma-separated string
     * @param line Comma-separated string containing doctor data
     * @return Doctor object
     */
    public static Doctor fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length >= 4) {
            return new Doctor(parts[0], parts[1], parts[2], parts[3]);
        }
        return null;
    }
}

