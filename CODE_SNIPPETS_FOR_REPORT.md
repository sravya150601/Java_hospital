# Code Snippets for Project Report

This document contains important code snippets to include in your project report to demonstrate actions, events, validation, and information manipulation.

---

## 1. Authentication and Validation

### User Login Validation
```java
// From LoginScreen.java
private void handleLogin() {
    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword());
    
    // Input validation
    if (username.isEmpty() || password.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "Please enter both username and password.",
            "Login Error",
            JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    // Authenticate user
    User authenticatedUser = authenticateUser(username, password);
    
    if (authenticatedUser != null) {
        this.dispose(); // Close login window
        
        // Open appropriate dashboard based on role
        if (authenticatedUser.getRole().equals("Admin")) {
            new AdminDashboard().setVisible(true);
        } else if (authenticatedUser.getRole().equals("Receptionist")) {
            new ReceptionistDashboard().setVisible(true);
        }
    } else {
        JOptionPane.showMessageDialog(this,
            "Invalid username or password.",
            "Login Failed",
            JOptionPane.ERROR_MESSAGE);
    }
}
```

---

## 2. Event Handling

### Button Action Listener
```java
// From AdminDashboard.java - Add Doctor Button
JButton addButton = new JButton("Add");
addButton.addActionListener(e -> addDoctor());

private void addDoctor() {
    // Validate input
    String id = doctorIdField.getText().trim();
    String name = doctorNameField.getText().trim();
    String phone = doctorPhoneField.getText().trim();
    String specialization = doctorSpecField.getText().trim();
    
    if (id.isEmpty() || name.isEmpty() || 
        phone.isEmpty() || specialization.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "Please fill in all fields.",
            "Validation Error",
            JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    // Add or update doctor
    boolean exists = false;
    for (int i = 0; i < doctors.size(); i++) {
        if (doctors.get(i).getId().equals(id)) {
            doctors.set(i, new Doctor(id, name, phone, specialization));
            exists = true;
            break;
        }
    }
    
    if (!exists) {
        doctors.add(new Doctor(id, name, phone, specialization));
    }
    
    // Save and refresh
    DataManager.saveDoctors(doctors);
    loadDoctorData();
    clearDoctorForm();
    
    JOptionPane.showMessageDialog(this,
        "Doctor " + (exists ? "updated" : "added") + " successfully!");
}
```

### Table Selection Listener
```java
// From AdminDashboard.java
doctorTable.getSelectionModel().addListSelectionListener(e -> {
    if (!e.getValueIsAdjusting() && doctorTable.getSelectedRow() != -1) {
        populateDoctorForm();
    }
});

private void populateDoctorForm() {
    int selectedRow = doctorTable.getSelectedRow();
    if (selectedRow != -1) {
        doctorIdField.setText(doctorTableModel.getValueAt(selectedRow, 0).toString());
        doctorNameField.setText(doctorTableModel.getValueAt(selectedRow, 1).toString());
        doctorPhoneField.setText(doctorTableModel.getValueAt(selectedRow, 2).toString());
        doctorSpecField.setText(doctorTableModel.getValueAt(selectedRow, 3).toString());
    }
}
```

### Combo Box Selection Listener
```java
// From ReceptionistDashboard.java
doctorNameCombo.addActionListener(e -> updateDepartmentFromDoctor());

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
```

---

## 3. Input Validation

### Empty Field Validation
```java
// From ReceptionistDashboard.java
String patientId = patientIdField.getText().trim();
String patientName = patientNameField.getText().trim();
String patientPhone = patientPhoneField.getText().trim();
String ageText = patientAgeField.getText().trim();

if (patientId.isEmpty() || patientName.isEmpty() || 
    patientPhone.isEmpty() || ageText.isEmpty()) {
    JOptionPane.showMessageDialog(this,
        "Please fill in all patient information fields.",
        "Validation Error",
        JOptionPane.ERROR_MESSAGE);
    return;
}
```

### Age Validation
```java
// From AdminDashboard.java - Patient Management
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
```

### Appointment Conflict Validation
```java
// From ReceptionistDashboard.java
// Check for conflicts
for (Appointment appt : appointments) {
    // Check doctor conflict
    if (appt.getDoctorName().equals(doctorName) && 
        appt.getDate().equals(date) && 
        appt.getTime().equals(time)) {
        JOptionPane.showMessageDialog(this,
            "Doctor already has an appointment at this time.",
            "Schedule Conflict",
            JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    // Check patient conflict
    if (appt.getPatientId().equals(patientId) && 
        appt.getDate().equals(date) && 
        appt.getTime().equals(time)) {
        JOptionPane.showMessageDialog(this,
            "Patient already has an appointment at this time.",
            "Schedule Conflict",
            JOptionPane.ERROR_MESSAGE);
        return;
    }
}
```

---

## 4. Data Persistence

### Saving Data to File
```java
// From DataManager.java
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
```

### Loading Data from File
```java
// From DataManager.java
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
```

### Object Serialization
```java
// From Doctor.java
@Override
public String toString() {
    return id + "," + name + "," + phone + "," + specialization;
}

public static Doctor fromString(String line) {
    String[] parts = line.split(",");
    if (parts.length >= 4) {
        return new Doctor(parts[0], parts[1], parts[2], parts[3]);
    }
    return null;
}
```

---

## 5. Information Manipulation

### Filtering Data by Criteria
```java
// From DoctorAppointmentsDialog.java
private void loadAppointmentData() {
    tableModel.setRowCount(0);
    for (Appointment appointment : appointments) {
        if (appointment.getDoctorName().equals(doctorName)) {
            tableModel.addRow(new Object[]{
                appointment.getPatientName(),
                appointment.getDate(),
                appointment.getTime()
            });
        }
    }
}
```

### Updating Existing Records
```java
// From AdminDashboard.java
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
```

### Removing Records
```java
// From AdminDashboard.java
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
            "Doctor removed successfully!");
    }
}
```

### Building Complex Objects
```java
// From ReceptionistDashboard.java
// Build symptoms string
StringBuilder symptoms = new StringBuilder();
if (feverCheck.isSelected()) symptoms.append("Fever ");
if (diarrheaCheck.isSelected()) symptoms.append("Diarrhea ");
if (headacheCheck.isSelected()) symptoms.append("Headache ");

String notes = additionalNotesArea.getText().trim();

// Create appointment
Appointment newAppointment = new Appointment(
    patientId, patientName, 
    doctorId, doctorName, 
    date, time, 
    symptoms.toString().trim(), 
    notes
);

appointments.add(newAppointment);
DataManager.saveAppointments(appointments);
```

---

## 6. GUI Layout Management

### GridBagLayout Example
```java
// From ReceptionistDashboard.java
JPanel formPanel = new JPanel(new GridBagLayout());
GridBagConstraints gbc = new GridBagConstraints();
gbc.insets = new Insets(5, 5, 5, 5);
gbc.fill = GridBagConstraints.HORIZONTAL;

// ID Label
gbc.gridx = 0;
gbc.gridy = 0;
gbc.weightx = 0.2;
formPanel.add(new JLabel("ID:"), gbc);

// ID Field
gbc.gridx = 1;
gbc.weightx = 0.6;
patientIdField = new JTextField(20);
formPanel.add(patientIdField, gbc);

// Button
gbc.gridx = 2;
gbc.weightx = 0.2;
JButton existingPatientBtn = new JButton("Existing Patient");
formPanel.add(existingPatientBtn, gbc);
```

### BorderLayout Example
```java
// From LoginScreen.java
JPanel mainPanel = new JPanel();
mainPanel.setLayout(new BorderLayout());

mainPanel.add(titlePanel, BorderLayout.NORTH);
mainPanel.add(formPanel, BorderLayout.CENTER);
mainPanel.add(infoPanel, BorderLayout.SOUTH);
```

---

## 7. Dialog Management

### Opening a Modal Dialog
```java
// From ReceptionistDashboard.java
private void openPatientListDialog() {
    PatientListDialog dialog = new PatientListDialog(this, patients);
    dialog.setVisible(true);
    
    // Get selected patient (modal dialog blocks until closed)
    Patient selectedPatient = dialog.getSelectedPatient();
    if (selectedPatient != null) {
        populatePatientInfo(selectedPatient);
    }
}
```

### Dialog Return Value
```java
// From PatientListDialog.java
private Patient selectedPatient;

private void selectPatient() {
    int selectedRow = patientTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this,
            "Please select a patient.",
            "No Selection",
            JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    String patientId = tableModel.getValueAt(selectedRow, 0).toString();
    for (Patient patient : patients) {
        if (patient.getId().equals(patientId)) {
            selectedPatient = patient;
            break;
        }
    }
    
    dispose();
}

public Patient getSelectedPatient() {
    return selectedPatient;
}
```

---

## 8. Focus Listeners for Placeholder Text

```java
// From ReceptionistDashboard.java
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
```

---

## 9. Table Model Management

### Creating Non-Editable Table
```java
// From AdminDashboard.java
String[] columnNames = {"ID", "Name", "Phone", "Specialization"};
doctorTableModel = new DefaultTableModel(columnNames, 0) {
    @Override
    public boolean isCellEditable(int row, int column) {
        return false; // Make table read-only
    }
};

doctorTable = new JTable(doctorTableModel);
doctorTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
```

### Populating Table
```java
// From AdminDashboard.java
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
```

---

## 10. Application Initialization

```java
// From ClinicManagementSystem.java
public static void main(String[] args) {
    // Set system look and feel
    try {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    } catch (Exception e) {
        System.err.println("Could not set system look and feel");
    }
    
    // Initialize data files
    DataManager.initializeDataFiles();
    
    // Launch application
    SwingUtilities.invokeLater(() -> {
        LoginScreen loginScreen = new LoginScreen();
        loginScreen.setVisible(true);
    });
}
```

---

## Usage in Report

These code snippets demonstrate:

1. **Actions**: Button clicks, form submissions, data operations
2. **Events**: Listeners for buttons, tables, combo boxes, focus
3. **Validation**: Empty fields, data types, business rules, conflicts
4. **Information Manipulation**: CRUD operations, filtering, searching, updating

Include relevant snippets in your report to showcase:
- Event-driven programming
- Input validation techniques
- Data persistence methods
- GUI component interactions
- OOP principles in practice

---

**Note:** Copy the most relevant snippets to your project report document with appropriate explanations.

