package models;

/**
 * Appointment class represents a medical appointment
 * Links a patient with a doctor at a specific date and time
 */
public class Appointment {
    private String patientId;
    private String patientName;
    private String doctorId;
    private String doctorName;
    private String date; // Format: yyyy-MM-dd
    private String time; // Format: HH:mm
    private String symptoms;
    private String notes;
    
    /**
     * Constructor to create a new Appointment
     * @param patientId Patient's unique identifier
     * @param patientName Patient's name
     * @param doctorId Doctor's unique identifier
     * @param doctorName Doctor's name
     * @param date Appointment date
     * @param time Appointment time
     * @param symptoms Patient symptoms
     * @param notes Additional notes
     */
    public Appointment(String patientId, String patientName, String doctorId, 
                      String doctorName, String date, String time, String symptoms, String notes) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.date = date;
        this.time = time;
        this.symptoms = symptoms;
        this.notes = notes;
    }
    
    // Getters and Setters
    public String getPatientId() {
        return patientId;
    }
    
    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }
    
    public String getPatientName() {
        return patientName;
    }
    
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }
    
    public String getDoctorId() {
        return doctorId;
    }
    
    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }
    
    public String getDoctorName() {
        return doctorName;
    }
    
    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }
    
    public String getDate() {
        return date;
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    public String getTime() {
        return time;
    }
    
    public void setTime(String time) {
        this.time = time;
    }
    
    public String getSymptoms() {
        return symptoms;
    }
    
    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    /**
     * Converts appointment object to string format for file storage
     * @return Pipe-separated string of appointment attributes
     */
    @Override
    public String toString() {
        return patientId + "|" + patientName + "|" + doctorId + "|" + doctorName + "|" + 
               date + "|" + time + "|" + symptoms.replace("|", ";") + "|" + notes.replace("|", ";");
    }
    
    /**
     * Creates an Appointment object from a pipe-separated string
     * @param line Pipe-separated string containing appointment data
     * @return Appointment object
     */
    public static Appointment fromString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length >= 8) {
            return new Appointment(parts[0], parts[1], parts[2], parts[3], 
                                 parts[4], parts[5], parts[6].replace(";", "|"), parts[7].replace(";", "|"));
        }
        return null;
    }
}

