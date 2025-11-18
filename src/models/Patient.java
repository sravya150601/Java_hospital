package models;

/**
 * Patient class represents a patient in the clinic
 * Stores patient's personal and medical information
 */
public class Patient {
    private String id;
    private String name;
    private String phone;
    private int age;
    private String medicalHistory;
    private String gender;
    
    /**
     * Constructor to create a new Patient
     * @param id Unique patient identifier
     * @param name Patient's full name
     * @param phone Contact phone number
     * @param age Patient's age
     * @param medicalHistory Medical history and notes
     * @param gender Patient's gender
     */
    public Patient(String id, String name, String phone, int age, String medicalHistory, String gender) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.age = age;
        this.medicalHistory = medicalHistory;
        this.gender = gender;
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
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public String getMedicalHistory() {
        return medicalHistory;
    }
    
    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }
    
    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    /**
     * Converts patient object to string format for file storage
     * @return Comma-separated string of patient attributes
     */
    @Override
    public String toString() {
        return id + "," + name + "," + phone + "," + age + "," + medicalHistory.replace(",", ";") + "," + gender;
    }
    
    /**
     * Creates a Patient object from a comma-separated string
     * @param line Comma-separated string containing patient data
     * @return Patient object
     */
    public static Patient fromString(String line) {
        String[] parts = line.split(",");
        if (parts.length >= 6) {
            return new Patient(parts[0], parts[1], parts[2], 
                             Integer.parseInt(parts[3]), 
                             parts[4].replace(";", ","), 
                             parts[5]);
        }
        return null;
    }
}

