package gui;

import models.Doctor;
import models.Patient;
import utils.DataManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * AdminDashboard provides the main interface for administrative users
 * Allows management of doctors and patients through tabbed interface
 */
public class AdminDashboard extends JFrame {
    // Doctor tab components
    private DefaultTableModel doctorTableModel;
    private JTable doctorTable;
    private JTextField doctorIdField, doctorNameField, doctorPhoneField, doctorSpecField;
    private List<Doctor> doctors;
    
    // Patient tab components
    private DefaultTableModel patientTableModel;
    private JTable patientTable;
    private JTextField patientIdField, patientNameField, patientPhoneField, patientAgeField;
    private JTextArea patientMedicalHistoryArea;
    private JComboBox<String> patientGenderCombo;
    private List<Patient> patients;
    
    /**
     * Constructor initializes the admin dashboard
     */
    public AdminDashboard() {
        // Load data from files
        doctors = DataManager.loadDoctors();
        patients = DataManager.loadPatients();
        
        // Set up the frame
        setTitle("Admin Dashboard - Clinic Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Initialize UI components
        initializeComponents();
        
        // Load existing data into tables
        loadDoctorData();
        loadPatientData();
    }
    
    /**
     * Initializes and arranges all UI components
     */
    private void initializeComponents() {
        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Add tabs
        tabbedPane.addTab("Doctors", createDoctorPanel());
        tabbedPane.addTab("Patients", createPatientPanel());
        
        add(tabbedPane);
    }
    
    /**
     * Creates the doctor management panel
     * @return JPanel containing doctor management interface
     */
    private JPanel createDoctorPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Doctors List"));
        
        // Create table
        String[] columnNames = {"ID", "Name", "Phone", "Specialization"};
        doctorTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        doctorTable = new JTable(doctorTableModel);
        doctorTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        doctorTable.setFont(new Font("Arial", Font.PLAIN, 12));
        doctorTable.setRowHeight(25);
        
        // Add selection listener to populate form when row is selected
        doctorTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && doctorTable.getSelectedRow() != -1) {
                populateDoctorForm();
            }
        });
        
        JScrollPane tableScrollPane = new JScrollPane(doctorTable);
        tablePanel.add(tableScrollPane, BorderLayout.CENTER);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Doctor Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("ID:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        doctorIdField = new JTextField(20);
        formPanel.add(doctorIdField, gbc);
        
        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Name:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        doctorNameField = new JTextField(20);
        formPanel.add(doctorNameField, gbc);
        
        // Phone
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Phone:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        doctorPhoneField = new JTextField(20);
        formPanel.add(doctorPhoneField, gbc);
        
        // Specialization
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Specialization:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        doctorSpecField = new JTextField(20);
        formPanel.add(doctorSpecField, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton addButton = new JButton("Add");
        addButton.setPreferredSize(new Dimension(150, 35));
        addButton.addActionListener(e -> addDoctor());
        
        JButton removeButton = new JButton("Remove");
        removeButton.setPreferredSize(new Dimension(150, 35));
        removeButton.addActionListener(e -> removeDoctor());
        
        JButton clearButton = new JButton("Clear");
        clearButton.setPreferredSize(new Dimension(150, 35));
        clearButton.addActionListener(e -> clearDoctorForm());
        
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(clearButton);
        
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        // Add components to main panel
        panel.add(tablePanel, BorderLayout.CENTER);
        panel.add(formPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * Creates the patient management panel
     * @return JPanel containing patient management interface
     */
    private JPanel createPatientPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Patients List"));
        
        // Create table
        String[] columnNames = {"ID", "Name", "Age", "Phone", "Medical History", "Gender"};
        patientTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        patientTable = new JTable(patientTableModel);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patientTable.setFont(new Font("Arial", Font.PLAIN, 12));
        patientTable.setRowHeight(25);
        
        // Add selection listener
        patientTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && patientTable.getSelectedRow() != -1) {
                populatePatientForm();
            }
        });
        
        JScrollPane tableScrollPane = new JScrollPane(patientTable);
        tablePanel.add(tableScrollPane, BorderLayout.CENTER);
        
        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Patient Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("ID:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        patientIdField = new JTextField(20);
        formPanel.add(patientIdField, gbc);
        
        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        
        gbc.gridx = 1;
        patientNameField = new JTextField(20);
        formPanel.add(patientNameField, gbc);
        
        // Age
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Age:"), gbc);
        
        gbc.gridx = 1;
        patientAgeField = new JTextField(20);
        formPanel.add(patientAgeField, gbc);
        
        // Phone
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Phone:"), gbc);
        
        gbc.gridx = 1;
        patientPhoneField = new JTextField(20);
        formPanel.add(patientPhoneField, gbc);
        
        // Medical History
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Medical History:"), gbc);
        
        gbc.gridx = 1;
        patientMedicalHistoryArea = new JTextArea(3, 20);
        patientMedicalHistoryArea.setLineWrap(true);
        patientMedicalHistoryArea.setWrapStyleWord(true);
        JScrollPane medicalScrollPane = new JScrollPane(patientMedicalHistoryArea);
        formPanel.add(medicalScrollPane, gbc);
        
        // Gender
        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("Gender:"), gbc);
        
        gbc.gridx = 1;
        patientGenderCombo = new JComboBox<>(new String[]{"Male", "Female"});
        formPanel.add(patientGenderCombo, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton addButton = new JButton("Add");
        addButton.setPreferredSize(new Dimension(150, 35));
        addButton.addActionListener(e -> addPatient());
        
        JButton removeButton = new JButton("Remove");
        removeButton.setPreferredSize(new Dimension(150, 35));
        removeButton.addActionListener(e -> removePatient());
        
        JButton clearButton = new JButton("Clear");
        clearButton.setPreferredSize(new Dimension(150, 35));
        clearButton.addActionListener(e -> clearPatientForm());
        
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(clearButton);
        
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        // Add components to main panel
        panel.add(tablePanel, BorderLayout.CENTER);
        panel.add(formPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    // ==================== DOCTOR OPERATIONS ====================
    
    /**
     * Loads doctor data into the table
     */
    private void loadDoctorData() {
        doctorTableModel.setRowCount(0);
        for (Doctor doctor : doctors) {
            doctorTableModel.addRow(new Object[]{
                doctor.getId(),
                doctor.getName(),
                doctor.getPhone(),
                doctor.getSpecialization()
            });
        }
    }
    
    /**
     * Populates the doctor form with selected row data
     */
    private void populateDoctorForm() {
        int selectedRow = doctorTable.getSelectedRow();
        if (selectedRow != -1) {
            doctorIdField.setText(doctorTableModel.getValueAt(selectedRow, 0).toString());
            doctorNameField.setText(doctorTableModel.getValueAt(selectedRow, 1).toString());
            doctorPhoneField.setText(doctorTableModel.getValueAt(selectedRow, 2).toString());
            doctorSpecField.setText(doctorTableModel.getValueAt(selectedRow, 3).toString());
        }
    }
    
    /**
     * Adds a new doctor or updates existing one
     */
    private void addDoctor() {
        // Validate input
        String id = doctorIdField.getText().trim();
        String name = doctorNameField.getText().trim();
        String phone = doctorPhoneField.getText().trim();
        String specialization = doctorSpecField.getText().trim();
        
        if (id.isEmpty() || name.isEmpty() || phone.isEmpty() || specialization.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill in all fields.",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check if doctor ID already exists
        boolean exists = false;
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId().equals(id)) {
                // Update existing doctor
                doctors.set(i, new Doctor(id, name, phone, specialization));
                exists = true;
                break;
            }
        }
        
        if (!exists) {
            // Add new doctor
            doctors.add(new Doctor(id, name, phone, specialization));
        }
        
        // Save to file and refresh table
        DataManager.saveDoctors(doctors);
        loadDoctorData();
        clearDoctorForm();
        
        JOptionPane.showMessageDialog(this,
            "Doctor " + (exists ? "updated" : "added") + " successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Removes the selected doctor
     */
    private void removeDoctor() {
        int selectedRow = doctorTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a doctor to remove.",
                "Selection Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to remove this doctor?",
            "Confirm Removal",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String id = doctorTableModel.getValueAt(selectedRow, 0).toString();
            doctors.removeIf(doctor -> doctor.getId().equals(id));
            
            DataManager.saveDoctors(doctors);
            loadDoctorData();
            clearDoctorForm();
            
            JOptionPane.showMessageDialog(this,
                "Doctor removed successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Clears the doctor form fields
     */
    private void clearDoctorForm() {
        doctorIdField.setText("");
        doctorNameField.setText("");
        doctorPhoneField.setText("");
        doctorSpecField.setText("");
        doctorTable.clearSelection();
    }
    
    // ==================== PATIENT OPERATIONS ====================
    
    /**
     * Loads patient data into the table
     */
    private void loadPatientData() {
        patientTableModel.setRowCount(0);
        for (Patient patient : patients) {
            patientTableModel.addRow(new Object[]{
                patient.getId(),
                patient.getName(),
                patient.getAge(),
                patient.getPhone(),
                patient.getMedicalHistory(),
                patient.getGender()
            });
        }
    }
    
    /**
     * Populates the patient form with selected row data
     */
    private void populatePatientForm() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow != -1) {
            patientIdField.setText(patientTableModel.getValueAt(selectedRow, 0).toString());
            patientNameField.setText(patientTableModel.getValueAt(selectedRow, 1).toString());
            patientAgeField.setText(patientTableModel.getValueAt(selectedRow, 2).toString());
            patientPhoneField.setText(patientTableModel.getValueAt(selectedRow, 3).toString());
            patientMedicalHistoryArea.setText(patientTableModel.getValueAt(selectedRow, 4).toString());
            patientGenderCombo.setSelectedItem(patientTableModel.getValueAt(selectedRow, 5).toString());
        }
    }
    
    /**
     * Adds a new patient or updates existing one
     */
    private void addPatient() {
        // Validate input
        String id = patientIdField.getText().trim();
        String name = patientNameField.getText().trim();
        String ageText = patientAgeField.getText().trim();
        String phone = patientPhoneField.getText().trim();
        String medicalHistory = patientMedicalHistoryArea.getText().trim();
        String gender = (String) patientGenderCombo.getSelectedItem();
        
        if (id.isEmpty() || name.isEmpty() || ageText.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill in all required fields.",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int age;
        try {
            age = Integer.parseInt(ageText);
            if (age <= 0) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid age.",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Check if patient ID already exists
        boolean exists = false;
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId().equals(id)) {
                // Update existing patient
                patients.set(i, new Patient(id, name, phone, age, medicalHistory, gender));
                exists = true;
                break;
            }
        }
        
        if (!exists) {
            // Add new patient
            patients.add(new Patient(id, name, phone, age, medicalHistory, gender));
        }
        
        // Save to file and refresh table
        DataManager.savePatients(patients);
        loadPatientData();
        clearPatientForm();
        
        JOptionPane.showMessageDialog(this,
            "Patient " + (exists ? "updated" : "added") + " successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Removes the selected patient
     */
    private void removePatient() {
        int selectedRow = patientTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a patient to remove.",
                "Selection Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to remove this patient?",
            "Confirm Removal",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String id = patientTableModel.getValueAt(selectedRow, 0).toString();
            patients.removeIf(patient -> patient.getId().equals(id));
            
            DataManager.savePatients(patients);
            loadPatientData();
            clearPatientForm();
            
            JOptionPane.showMessageDialog(this,
                "Patient removed successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Clears the patient form fields
     */
    private void clearPatientForm() {
        patientIdField.setText("");
        patientNameField.setText("");
        patientAgeField.setText("");
        patientPhoneField.setText("");
        patientMedicalHistoryArea.setText("");
        patientGenderCombo.setSelectedIndex(0);
        patientTable.clearSelection();
    }
}

