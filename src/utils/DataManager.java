package utils;

import models.Doctor;
import models.Patient;
import models.Appointment;
import models.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DataManager handles all file I/O operations for data persistence
 * Manages loading and saving of doctors, patients, appointments, and users
 */
public class DataManager {
    private static final String DOCTORS_FILE = "data/doctors.txt";
    private static final String PATIENTS_FILE = "data/patients.txt";
    private static final String APPOINTMENTS_FILE = "data/appointments.txt";
    private static final String USERS_FILE = "data/users.txt";
    
    /**
     * Initializes data directory and files if they don't exist
     * Creates default admin and receptionist users
     */
    public static void initializeDataFiles() {
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdir();
        }
        
        // Create files if they don't exist
        createFileIfNotExists(DOCTORS_FILE);
        createFileIfNotExists(PATIENTS_FILE);
        createFileIfNotExists(APPOINTMENTS_FILE);
        
        // Initialize users file with default users if it doesn't exist
        File usersFile = new File(USERS_FILE);
        if (!usersFile.exists()) {
            List<User> defaultUsers = new ArrayList<>();
            defaultUsers.add(new User("admin", "admin123", "Admin"));
            defaultUsers.add(new User("receptionist", "recep123", "Receptionist"));
            saveUsers(defaultUsers);
        }
    }
    
    /**
     * Creates a file if it doesn't already exist
     * @param filename Path to the file
     */
    private static void createFileIfNotExists(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.err.println("Error creating file: " + filename);
                e.printStackTrace();
            }
        }
    }
    
    // ==================== DOCTOR OPERATIONS ====================
    
    /**
     * Loads all doctors from file
     * @return List of Doctor objects
     */
    public static List<Doctor> loadDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(DOCTORS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Doctor doctor = Doctor.fromString(line);
                    if (doctor != null) {
                        doctors.add(doctor);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading doctors: " + e.getMessage());
        }
        return doctors;
    }
    
    /**
     * Saves all doctors to file
     * @param doctors List of Doctor objects to save
     */
    public static void saveDoctors(List<Doctor> doctors) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DOCTORS_FILE))) {
            for (Doctor doctor : doctors) {
                writer.write(doctor.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving doctors: " + e.getMessage());
        }
    }
    
    // ==================== PATIENT OPERATIONS ====================
    
    /**
     * Loads all patients from file
     * @return List of Patient objects
     */
    public static List<Patient> loadPatients() {
        List<Patient> patients = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(PATIENTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Patient patient = Patient.fromString(line);
                    if (patient != null) {
                        patients.add(patient);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading patients: " + e.getMessage());
        }
        return patients;
    }
    
    /**
     * Saves all patients to file
     * @param patients List of Patient objects to save
     */
    public static void savePatients(List<Patient> patients) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PATIENTS_FILE))) {
            for (Patient patient : patients) {
                writer.write(patient.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving patients: " + e.getMessage());
        }
    }
    
    // ==================== APPOINTMENT OPERATIONS ====================
    
    /**
     * Loads all appointments from file
     * @return List of Appointment objects
     */
    public static List<Appointment> loadAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(APPOINTMENTS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Appointment appointment = Appointment.fromString(line);
                    if (appointment != null) {
                        appointments.add(appointment);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading appointments: " + e.getMessage());
        }
        return appointments;
    }
    
    /**
     * Saves all appointments to file
     * @param appointments List of Appointment objects to save
     */
    public static void saveAppointments(List<Appointment> appointments) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(APPOINTMENTS_FILE))) {
            for (Appointment appointment : appointments) {
                writer.write(appointment.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving appointments: " + e.getMessage());
        }
    }
    
    // ==================== USER OPERATIONS ====================
    
    /**
     * Loads all users from file
     * @return List of User objects
     */
    public static List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    String[] parts = line.split(",");
                    if (parts.length >= 3) {
                        users.add(new User(parts[0], parts[1], parts[2]));
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading users: " + e.getMessage());
        }
        return users;
    }
    
    /**
     * Saves all users to file
     * @param users List of User objects to save
     */
    public static void saveUsers(List<User> users) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE))) {
            for (User user : users) {
                writer.write(user.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving users: " + e.getMessage());
        }
    }
}

