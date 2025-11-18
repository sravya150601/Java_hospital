package gui;

import models.Patient;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * PatientListDialog displays a list of existing patients
 * Allows selection of a patient for appointment booking
 */
public class PatientListDialog extends JDialog {
    private JTable patientTable;
    private DefaultTableModel tableModel;
    private Patient selectedPatient;
    private List<Patient> patients;
    
    /**
     * Constructor initializes the patient list dialog
     * @param parent The parent frame
     * @param patients List of patients to display
     */
    public PatientListDialog(JFrame parent, List<Patient> patients) {
        super(parent, "Patients List", true);
        this.patients = patients;
        this.selectedPatient = null;
        
        setSize(700, 400);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        initializeComponents();
        loadPatientData();
    }
    
    /**
     * Initializes and arranges all UI components
     */
    private void initializeComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Patients List");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titlePanel.add(titleLabel);
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create table
        String[] columnNames = {"ID", "Name", "Phone", "Age", "Gender", "Medical History"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        patientTable = new JTable(tableModel);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patientTable.setFont(new Font("Arial", Font.PLAIN, 12));
        patientTable.setRowHeight(25);
        
        // Set column widths
        patientTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        patientTable.getColumnModel().getColumn(1).setPreferredWidth(120);
        patientTable.getColumnModel().getColumn(2).setPreferredWidth(100);
        patientTable.getColumnModel().getColumn(3).setPreferredWidth(50);
        patientTable.getColumnModel().getColumn(4).setPreferredWidth(70);
        patientTable.getColumnModel().getColumn(5).setPreferredWidth(200);
        
        JScrollPane scrollPane = new JScrollPane(patientTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton selectButton = new JButton("Add Patient");
        selectButton.setPreferredSize(new Dimension(150, 35));
        selectButton.addActionListener(e -> selectPatient());
        
        JButton cancelButton = new JButton("Cancel");
        cancelButton.setPreferredSize(new Dimension(150, 35));
        cancelButton.addActionListener(e -> dispose());
        
        buttonPanel.add(selectButton);
        buttonPanel.add(cancelButton);
        
        // Add panels to dialog
        add(titlePanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Loads patient data into the table
     */
    private void loadPatientData() {
        tableModel.setRowCount(0);
        for (Patient patient : patients) {
            tableModel.addRow(new Object[]{
                patient.getId(),
                patient.getName(),
                patient.getPhone(),
                patient.getAge(),
                patient.getGender(),
                patient.getMedicalHistory()
            });
        }
    }
    
    /**
     * Handles patient selection
     */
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
        
        // Find the patient object
        for (Patient patient : patients) {
            if (patient.getId().equals(patientId)) {
                selectedPatient = patient;
                break;
            }
        }
        
        dispose();
    }
    
    /**
     * Gets the selected patient
     * @return The selected Patient object, or null if none selected
     */
    public Patient getSelectedPatient() {
        return selectedPatient;
    }
}

