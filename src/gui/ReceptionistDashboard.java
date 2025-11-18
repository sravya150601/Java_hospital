package gui;

import models.Appointment;
import models.Doctor;
import models.Patient;
import utils.DataManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * ReceptionistDashboard provides the interface for receptionist users
 * Allows booking appointments for patients with doctors
 */
public class ReceptionistDashboard extends JFrame {
    // Patient information components
    private JTextField patientIdField, patientNameField, patientPhoneField, patientAgeField;
    private JTextArea patientMedicalHistoryArea;
    private ButtonGroup genderGroup;
    private JRadioButton maleRadio, femaleRadio;
    private JCheckBox feverCheck, diarrheaCheck, headacheCheck;
    
    // Appointment details components
    private JComboBox<String> doctorNameCombo, departmentCombo;
    private JTextField appointmentDateField, appointmentTimeField;
    private JTextArea additionalNotesArea;
    
    // Data lists
    private List<Doctor> doctors;
    private List<Patient> patients;
    private List<Appointment> appointments;
    
    /**
     * Constructor initializes the receptionist dashboard
     */
    public ReceptionistDashboard() {
        // Load data from files
        doctors = DataManager.loadDoctors();
        patients = DataManager.loadPatients();
        appointments = DataManager.loadAppointments();
        
        // Set up the frame
        setTitle("Receptionist Dashboard - Clinic Management System");
        setSize(800, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Initialize UI components
        initializeComponents();
    }
    
    /**
     * Initializes and arranges all UI components
     */
    private void initializeComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(135, 206, 250)); // Sky blue
        headerPanel.setPreferredSize(new Dimension(800, 60));
        JLabel headerLabel = new JLabel("Clinic Management System");
        headerLabel.setFont(new Font("Serif", Font.BOLD, 28));
        headerPanel.add(headerLabel);
        
        // Content panel with scroll
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Add patient information panel
        contentPanel.add(createPatientInfoPanel());
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Add appointment details panel
        contentPanel.add(createAppointmentDetailsPanel());
        contentPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Add button panel
        contentPanel.add(createButtonPanel());
        
        // Footer panel
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(135, 206, 250));
        footerPanel.setPreferredSize(new Dimension(800, 40));
        JLabel footerLabel = new JLabel("We hope that You recover Soon");
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        footerLabel.setForeground(Color.RED);
        footerPanel.add(footerLabel);
        
        // Wrap content in scroll pane
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        // Add panels to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    /**
     * Creates the patient information panel
     * @return JPanel containing patient information fields
     */
    private JPanel createPatientInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2),
            "Patient Information:",
            0,
            0,
            new Font("Arial", Font.BOLD, 16)));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.2;
        panel.add(new JLabel("ID:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.6;
        patientIdField = new JTextField(20);
        panel.add(patientIdField, gbc);
        
        gbc.gridx = 2;
        gbc.weightx = 0.2;
        JButton existingPatientBtn = new JButton("Existing Patient");
        existingPatientBtn.addActionListener(e -> openPatientListDialog());
        panel.add(existingPatientBtn, gbc);
        
        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.2;
        panel.add(new JLabel("Name:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 0.8;
        patientNameField = new JTextField(20);
        panel.add(patientNameField, gbc);
        gbc.gridwidth = 1;
        
        // Phone
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.2;
        panel.add(new JLabel("Phone:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 0.8;
        patientPhoneField = new JTextField(20);
        panel.add(patientPhoneField, gbc);
        gbc.gridwidth = 1;
        
        // Age
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.2;
        panel.add(new JLabel("Age:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 0.8;
        patientAgeField = new JTextField(20);
        panel.add(patientAgeField, gbc);
        gbc.gridwidth = 1;
        
        // Medical History
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.2;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        panel.add(new JLabel("Medical History:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 0.8;
        gbc.anchor = GridBagConstraints.CENTER;
        patientMedicalHistoryArea = new JTextArea(3, 20);
        patientMedicalHistoryArea.setLineWrap(true);
        patientMedicalHistoryArea.setWrapStyleWord(true);
        JScrollPane medicalScrollPane = new JScrollPane(patientMedicalHistoryArea);
        panel.add(medicalScrollPane, gbc);
        gbc.gridwidth = 1;
        
        // Gender
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.weightx = 0.2;
        panel.add(new JLabel("Gender:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 0.8;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderGroup = new ButtonGroup();
        maleRadio = new JRadioButton("Male", true);
        femaleRadio = new JRadioButton("Female");
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        panel.add(genderPanel, gbc);
        gbc.gridwidth = 1;
        
        // Symptoms
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.weightx = 0.2;
        panel.add(new JLabel("Symptoms:"), gbc);
        
        gbc.gridx = 1;
        gbc.gridwidth = 2;
        gbc.weightx = 0.8;
        JPanel symptomsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        feverCheck = new JCheckBox("Fever");
        diarrheaCheck = new JCheckBox("Diarrhea");
        headacheCheck = new JCheckBox("Headache");
        symptomsPanel.add(feverCheck);
        symptomsPanel.add(diarrheaCheck);
        symptomsPanel.add(headacheCheck);
        panel.add(symptomsPanel, gbc);
        
        return panel;
    }
    
    /**
     * Creates the appointment details panel
     * @return JPanel containing appointment scheduling fields
     */
    private JPanel createAppointmentDetailsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.BLACK, 2),
            "Appointment Details:",
            0,
            0,
            new Font("Arial", Font.BOLD, 16)));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Doctor Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        panel.add(new JLabel("Doctor Name:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        doctorNameCombo = new JComboBox<>();
        updateDoctorComboBox();
        doctorNameCombo.addActionListener(e -> updateDepartmentFromDoctor());
        panel.add(doctorNameCombo, gbc);
        
        // Department
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        panel.add(new JLabel("Department:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        departmentCombo = new JComboBox<>();
        panel.add(departmentCombo, gbc);
        
        // Appointment Date
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        panel.add(new JLabel("Appointment Date:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        appointmentDateField = new JTextField(20);
        appointmentDateField.setText("yyyy-MM-dd");
        appointmentDateField.setForeground(Color.GRAY);
        appointmentDateField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (appointmentDateField.getText().equals("yyyy-MM-dd")) {
                    appointmentDateField.setText("");
                    appointmentDateField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (appointmentDateField.getText().isEmpty()) {
                    appointmentDateField.setText("yyyy-MM-dd");
                    appointmentDateField.setForeground(Color.GRAY);
                }
            }
        });
        panel.add(appointmentDateField, gbc);
        
        // Appointment Time
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.3;
        panel.add(new JLabel("Appointment Time:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        appointmentTimeField = new JTextField(20);
        appointmentTimeField.setText("HH:mm");
        appointmentTimeField.setForeground(Color.GRAY);
        appointmentTimeField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (appointmentTimeField.getText().equals("HH:mm")) {
                    appointmentTimeField.setText("");
                    appointmentTimeField.setForeground(Color.BLACK);
                }
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (appointmentTimeField.getText().isEmpty()) {
                    appointmentTimeField.setText("HH:mm");
                    appointmentTimeField.setForeground(Color.GRAY);
                }
            }
        });
        panel.add(appointmentTimeField, gbc);
        
        // Additional Notes
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.3;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        panel.add(new JLabel("Additional Notes:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.7;
        gbc.anchor = GridBagConstraints.CENTER;
        additionalNotesArea = new JTextArea(4, 20);
        additionalNotesArea.setLineWrap(true);
        additionalNotesArea.setWrapStyleWord(true);
        JScrollPane notesScrollPane = new JScrollPane(additionalNotesArea);
        panel.add(notesScrollPane, gbc);
        
        return panel;
    }
    
    /**
     * Creates the button panel with action buttons
     * @return JPanel containing action buttons
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        
        JButton displayDoctorApptBtn = new JButton("Display Doctor Appointments");
        displayDoctorApptBtn.setPreferredSize(new Dimension(220, 35));
        displayDoctorApptBtn.addActionListener(e -> openDoctorAppointmentsDialog());
        
        JButton bookBtn = new JButton("Book");
        bookBtn.setPreferredSize(new Dimension(120, 35));
        bookBtn.addActionListener(e -> bookAppointment());
        
        JButton displayClinicApptBtn = new JButton("Display Clinic Appointments");
        displayClinicApptBtn.setPreferredSize(new Dimension(220, 35));
        displayClinicApptBtn.addActionListener(e -> openClinicAppointmentsDialog());
        
        panel.add(displayDoctorApptBtn);
        panel.add(bookBtn);
        panel.add(displayClinicApptBtn);
        
        return panel;
    }
    
    /**
     * Updates the doctor combo box with available doctors
     */
    private void updateDoctorComboBox() {
        doctorNameCombo.removeAllItems();
        for (Doctor doctor : doctors) {
            doctorNameCombo.addItem(doctor.getName());
        }
    }
    
    /**
     * Updates the department combo box based on selected doctor
     */
    private void updateDepartmentFromDoctor() {
        String selectedDoctor = (String) doctorNameCombo.getSelectedItem();
        if (selectedDoctor != null) {
            for (Doctor doctor : doctors) {
                if (doctor.getName().equals(selectedDoctor)) {
                    departmentCombo.removeAllItems();
                    departmentCombo.addItem(doctor.getSpecialization());
                    break;
                }
            }
        }
    }
    
    /**
     * Opens the patient list dialog for selecting existing patients
     */
    private void openPatientListDialog() {
        PatientListDialog dialog = new PatientListDialog(this, patients);
        dialog.setVisible(true);
        
        // Get selected patient
        Patient selectedPatient = dialog.getSelectedPatient();
        if (selectedPatient != null) {
            populatePatientInfo(selectedPatient);
        }
    }
    
    /**
     * Populates patient information fields with selected patient data
     * @param patient The patient to display
     */
    private void populatePatientInfo(Patient patient) {
        patientIdField.setText(patient.getId());
        patientNameField.setText(patient.getName());
        patientPhoneField.setText(patient.getPhone());
        patientAgeField.setText(String.valueOf(patient.getAge()));
        patientMedicalHistoryArea.setText(patient.getMedicalHistory());
        
        if (patient.getGender().equals("Male")) {
            maleRadio.setSelected(true);
        } else {
            femaleRadio.setSelected(true);
        }
    }
    
    /**
     * Opens the doctor appointments dialog
     */
    private void openDoctorAppointmentsDialog() {
        String selectedDoctor = (String) doctorNameCombo.getSelectedItem();
        if (selectedDoctor == null) {
            JOptionPane.showMessageDialog(this,
                "Please select a doctor first.",
                "No Doctor Selected",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        DoctorAppointmentsDialog dialog = new DoctorAppointmentsDialog(this, appointments, selectedDoctor);
        dialog.setVisible(true);
    }
    
    /**
     * Opens the clinic appointments dialog
     */
    private void openClinicAppointmentsDialog() {
        ClinicAppointmentsDialog dialog = new ClinicAppointmentsDialog(this, appointments);
        dialog.setVisible(true);
    }
    
    /**
     * Books a new appointment
     */
    private void bookAppointment() {
        // Validate patient information
        String patientId = patientIdField.getText().trim();
        String patientName = patientNameField.getText().trim();
        String patientPhone = patientPhoneField.getText().trim();
        String ageText = patientAgeField.getText().trim();
        String medicalHistory = patientMedicalHistoryArea.getText().trim();
        String gender = maleRadio.isSelected() ? "Male" : "Female";
        
        if (patientId.isEmpty() || patientName.isEmpty() || patientPhone.isEmpty() || ageText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill in all patient information fields.",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int age;
        try {
            age = Integer.parseInt(ageText);
            if (age <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid age.",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Validate appointment details
        String doctorName = (String) doctorNameCombo.getSelectedItem();
        String date = appointmentDateField.getText().trim();
        String time = appointmentTimeField.getText().trim();
        
        if (doctorName == null || date.equals("yyyy-MM-dd") || time.equals("HH:mm")) {
            JOptionPane.showMessageDialog(this,
                "Please fill in all appointment details.",
                "Validation Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Get doctor ID
        String doctorId = "";
        for (Doctor doctor : doctors) {
            if (doctor.getName().equals(doctorName)) {
                doctorId = doctor.getId();
                break;
            }
        }
        
        // Check for conflicts
        for (Appointment appt : appointments) {
            // Check doctor conflict
            if (appt.getDoctorName().equals(doctorName) && appt.getDate().equals(date) && appt.getTime().equals(time)) {
                JOptionPane.showMessageDialog(this,
                    "Doctor already has an appointment at this time.",
                    "Schedule Conflict",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            // Check patient conflict
            if (appt.getPatientId().equals(patientId) && appt.getDate().equals(date) && appt.getTime().equals(time)) {
                JOptionPane.showMessageDialog(this,
                    "Patient already has an appointment at this time.",
                    "Schedule Conflict",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        
        // Build symptoms string
        StringBuilder symptoms = new StringBuilder();
        if (feverCheck.isSelected()) symptoms.append("Fever ");
        if (diarrheaCheck.isSelected()) symptoms.append("Diarrhea ");
        if (headacheCheck.isSelected()) symptoms.append("Headache ");
        
        String notes = additionalNotesArea.getText().trim();
        
        // Save or update patient
        boolean patientExists = false;
        for (int i = 0; i < patients.size(); i++) {
            if (patients.get(i).getId().equals(patientId)) {
                patients.set(i, new Patient(patientId, patientName, patientPhone, age, medicalHistory, gender));
                patientExists = true;
                break;
            }
        }
        
        if (!patientExists) {
            patients.add(new Patient(patientId, patientName, patientPhone, age, medicalHistory, gender));
        }
        DataManager.savePatients(patients);
        
        // Create and save appointment
        Appointment newAppointment = new Appointment(patientId, patientName, doctorId, doctorName, 
                                                     date, time, symptoms.toString().trim(), notes);
        appointments.add(newAppointment);
        DataManager.saveAppointments(appointments);
        
        JOptionPane.showMessageDialog(this,
            "Appointment booked successfully!",
            "Success",
            JOptionPane.INFORMATION_MESSAGE);
        
        // Clear form
        clearForm();
    }
    
    /**
     * Clears all form fields
     */
    private void clearForm() {
        patientIdField.setText("");
        patientNameField.setText("");
        patientPhoneField.setText("");
        patientAgeField.setText("");
        patientMedicalHistoryArea.setText("");
        maleRadio.setSelected(true);
        feverCheck.setSelected(false);
        diarrheaCheck.setSelected(false);
        headacheCheck.setSelected(false);
        appointmentDateField.setText("yyyy-MM-dd");
        appointmentDateField.setForeground(Color.GRAY);
        appointmentTimeField.setText("HH:mm");
        appointmentTimeField.setForeground(Color.GRAY);
        additionalNotesArea.setText("");
    }
}

