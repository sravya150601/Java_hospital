# Quick Start Guide - Clinic Management System

## Prerequisites
- Java Development Kit (JDK) 8 or higher installed
- Command line access or Java IDE

## Quick Start (5 Minutes)

### Step 1: Verify Java Installation
```bash
java -version
javac -version
```
Both commands should show version 8 or higher.

### Step 2: Navigate to Project Directory
```bash
cd hw-1
```

### Step 3: Run the Application

**On Windows:**
```bash
compile_and_run.bat
```

**On Linux/Mac:**
```bash
chmod +x compile_and_run.sh
./compile_and_run.sh
```

**Or manually:**
```bash
# Compile
javac -d bin -sourcepath src src/ClinicManagementSystem.java

# Run
java -cp bin ClinicManagementSystem
```

### Step 4: Login

**As Admin:**
- Username: `admin`
- Password: `admin123`

**As Receptionist:**
- Username: `receptionist`
- Password: `recep123`

## Common Tasks

### As Admin

**Add a New Doctor:**
1. Login as admin
2. Click the "Doctors" tab
3. Fill in: ID, Name, Phone, Specialization
4. Click "Add"

**Add a New Patient:**
1. Click the "Patients" tab
2. Fill in: ID, Name, Age, Phone, Medical History, Gender
3. Click "Add"

### As Receptionist

**Book an Appointment (New Patient):**
1. Login as receptionist
2. Fill in patient information:
   - ID, Name, Phone, Age, Medical History
   - Select Gender (Male/Female)
   - Check applicable Symptoms
3. Fill in appointment details:
   - Select Doctor from dropdown
   - Enter Date (yyyy-MM-dd format, e.g., 2025-11-20)
   - Enter Time (HH:mm format, e.g., 14:30)
   - Add any Additional Notes
4. Click "Book"

**Book an Appointment (Existing Patient):**
1. Login as receptionist
2. Click "Existing Patient" button
3. Select patient from the list
4. Click "Add Patient"
5. Patient info auto-fills
6. Fill in appointment details
7. Click "Book"

**View Doctor's Schedule:**
1. Select a doctor from the dropdown
2. Click "Display Doctor Appointments"
3. View the doctor's scheduled appointments

**View All Clinic Appointments:**
1. Click "Display Clinic Appointments"
2. View all scheduled appointments

## Data Files Location

All data is stored in the `data/` directory:
- `doctors.txt` - Doctor records
- `patients.txt` - Patient records  
- `appointments.txt` - Appointment records
- `users.txt` - User credentials

**Note:** Files are created automatically on first run with sample data.

## Troubleshooting

### "javac: command not found"
- Install JDK or add Java bin directory to PATH
- On Windows: Add `C:\Program Files\Java\jdk-X.X.X\bin` to PATH
- On Linux/Mac: Install using package manager (apt, yum, brew)

### "ClassNotFoundException"
- Make sure you're running from the project root directory
- Check that compilation completed without errors
- Verify `bin/` directory contains `.class` files

### "Data not saving"
- Check write permissions in project directory
- Verify `data/` directory exists
- Check console for error messages

### "Application window not appearing"
- Try running with explicit graphics mode:
  ```bash
  java -Djava.awt.headless=false -cp bin ClinicManagementSystem
  ```

## Sample Data

The application comes with 5 sample doctors and 5 sample patients:

**Doctors:**
- D001 - Dr. Sarah Johnson (Cardiology)
- D002 - Dr. Michael Chen (Pediatrics)
- D003 - Dr. Emily Williams (Orthopedics)
- D004 - Dr. James Brown (Neurology)
- D005 - Dr. Lisa Anderson (Dermatology)

**Patients:**
- P001 - John Smith (45, Male)
- P002 - Mary Johnson (32, Female)
- P003 - Robert Davis (28, Male)
- P004 - Patricia Wilson (55, Female)
- P005 - David Martinez (41, Male)

## Tips

1. **ID Format:** Use consistent ID format (e.g., D001, P001)
2. **Date Format:** Always use yyyy-MM-dd (e.g., 2025-11-20)
3. **Time Format:** Always use HH:mm (e.g., 14:30)
4. **Update Records:** Enter existing ID to update a record
5. **View Before Delete:** Select a row in the table before clicking Remove
6. **Conflict Check:** System automatically prevents double-booking

## Support

For issues or questions:
1. Check the full README.md for detailed documentation
2. Review PROJECT_REPORT.md for technical details
3. Check console output for error messages
4. Verify all prerequisites are installed

## IDE Setup (Optional)

### Eclipse:
1. File → Import → Existing Projects into Workspace
2. Select project directory
3. Right-click project → Build Path → Configure Build Path
4. Add `src` as source folder
5. Run → Run Configurations → Java Application
6. Main class: `ClinicManagementSystem`

### IntelliJ IDEA:
1. File → Open → Select project directory
2. Mark `src` as Sources Root
3. Run → Edit Configurations → Add New → Application
4. Main class: `ClinicManagementSystem`
5. Click Run

### NetBeans:
1. File → Open Project → Select project directory
2. Right-click project → Properties → Sources
3. Add `src` as source package folder
4. Right-click ClinicManagementSystem.java → Run File

---

**Enjoy using the Clinic Management System!**

