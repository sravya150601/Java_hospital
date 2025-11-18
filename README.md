# Clinic Management System

A comprehensive Java Swing application for managing clinic operations including doctors, patients, and appointments.

## Features

### 1. User Authentication
- **Two User Roles:**
  - **Admin**: Manages doctors and patients
  - **Receptionist**: Books appointments and manages schedules

### 2. Admin Dashboard
- **Doctor Management:**
  - Add new doctors with ID, name, phone, and specialization
  - Remove doctors from the system
  - View all registered doctors in a table
  - Update doctor information

- **Patient Management:**
  - Add new patients with comprehensive information (ID, name, age, phone, medical history, gender)
  - Remove patients from the system
  - View all registered patients in a table
  - Update patient information

### 3. Receptionist Dashboard
- **Appointment Booking:**
  - Create new patient records or select existing patients
  - Record patient symptoms (fever, diarrhea, headache)
  - Select doctor from dropdown list
  - Schedule appointments with date and time
  - Add additional notes
  - Automatic conflict detection for doctor and patient schedules

- **View Appointments:**
  - Display all appointments for a specific doctor
  - Display all clinic appointments
  - View detailed appointment information

### 4. Data Persistence
- All data is stored in text files in the `data/` directory:
  - `doctors.txt` - Doctor records
  - `patients.txt` - Patient records
  - `appointments.txt` - Appointment records
  - `users.txt` - User credentials
- Data persists between application runs
- Automatic file creation on first run

## Project Structure

```
hw-1/
├── src/
│   ├── models/
│   │   ├── User.java           # User model (Admin/Receptionist)
│   │   ├── Doctor.java         # Doctor model
│   │   ├── Patient.java        # Patient model
│   │   └── Appointment.java    # Appointment model
│   ├── utils/
│   │   └── DataManager.java    # Data persistence utilities
│   ├── gui/
│   │   ├── LoginScreen.java              # Login interface
│   │   ├── AdminDashboard.java           # Admin interface
│   │   ├── ReceptionistDashboard.java    # Receptionist interface
│   │   ├── PatientListDialog.java        # Patient selection dialog
│   │   ├── DoctorAppointmentsDialog.java # Doctor appointments viewer
│   │   └── ClinicAppointmentsDialog.java # All appointments viewer
│   └── ClinicManagementSystem.java       # Main application entry point
├── data/
│   ├── doctors.txt         # Doctor data file
│   ├── patients.txt        # Patient data file
│   ├── appointments.txt    # Appointment data file
│   └── users.txt           # User credentials
└── README.md               # This file
```

## Default Credentials

### Admin User
- Username: `admin`
- Password: `admin123`

### Receptionist User
- Username: `receptionist`
- Password: `recep123`

## How to Run

### Option 1: Using Command Line

1. **Compile the application:**
   ```bash
   javac -d bin -sourcepath src src/ClinicManagementSystem.java
   ```

2. **Run the application:**
   ```bash
   java -cp bin ClinicManagementSystem
   ```

### Option 2: Using an IDE (Eclipse, IntelliJ IDEA, NetBeans)

1. Import the project into your IDE
2. Set `src/ClinicManagementSystem.java` as the main class
3. Run the project

## Sample Data

The application comes with pre-populated sample data:

### Sample Doctors
- Dr. Sarah Johnson - Cardiology
- Dr. Michael Chen - Pediatrics
- Dr. Emily Williams - Orthopedics
- Dr. James Brown - Neurology
- Dr. Lisa Anderson - Dermatology

### Sample Patients
- John Smith (45, Male) - Hypertension, Diabetes
- Mary Johnson (32, Female) - No medical history
- Robert Davis (28, Male) - Asthma
- Patricia Wilson (55, Female) - Arthritis
- David Martinez (41, Male) - No medical history

## Features Highlights

### Input Validation
- Empty field validation for all forms
- Age validation (must be positive integer)
- Date and time format validation
- Duplicate ID checking for doctors and patients

### Conflict Detection
- Prevents double-booking of doctors at the same time
- Prevents patients from having multiple appointments at the same time
- Real-time conflict checking before appointment confirmation

### User Interface
- Modern and intuitive GUI using Java Swing
- Tabbed interface for easy navigation
- Table-based data display for easy viewing
- Color-coded headers and sections
- Responsive layout management

### Data Management
- Automatic data saving after each operation
- Data loading on application startup
- File-based persistence (no database required)
- Comma-separated (CSV) format for easy editing

## Technical Details

- **Language:** Java
- **GUI Framework:** Java Swing
- **Layout Managers:** BorderLayout, GridBagLayout, FlowLayout, BoxLayout
- **Data Storage:** Text files (CSV format)
- **Design Pattern:** Model-View separation
- **OOP Principles:** Encapsulation, Inheritance, Abstraction

## Future Enhancements

- Add search functionality for patients and doctors
- Implement appointment editing and cancellation
- Add appointment reminders
- Generate reports (daily/weekly/monthly)
- Add patient medical records attachment
- Implement database integration (MySQL, PostgreSQL)
- Add email/SMS notifications
- Export data to PDF/Excel

## Contributors

Developed as part of a Java Programming course assignment.

## License

This project is developed for educational purposes.

