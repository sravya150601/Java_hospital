package gui;

import models.Appointment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * ClinicAppointmentsDialog displays all appointments in the clinic
 * Provides a comprehensive view of the clinic schedule
 */
public class ClinicAppointmentsDialog extends JDialog {
    private JTable appointmentTable;
    private DefaultTableModel tableModel;
    private List<Appointment> appointments;
    
    /**
     * Constructor initializes the clinic appointments dialog
     * @param parent The parent frame
     * @param appointments List of all appointments
     */
    public ClinicAppointmentsDialog(JFrame parent, List<Appointment> appointments) {
        super(parent, "Appointments History", true);
        this.appointments = appointments;
        
        setSize(850, 450);
        setLocationRelativeTo(parent);
        setResizable(false);
        
        initializeComponents();
        loadAppointmentData();
    }
    
    /**
     * Initializes and arranges all UI components
     */
    private void initializeComponents() {
        setLayout(new BorderLayout(10, 10));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(Color.WHITE);
        JLabel titleLabel = new JLabel("Appointments History - All Clinic Appointments");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titlePanel.add(titleLabel);
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create table
        String[] columnNames = {"Patient Name", "Doctor Name", "Appointment Date", "Appointment Time"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        appointmentTable = new JTable(tableModel);
        appointmentTable.setFont(new Font("Arial", Font.PLAIN, 12));
        appointmentTable.setRowHeight(25);
        
        // Set column widths
        appointmentTable.getColumnModel().getColumn(0).setPreferredWidth(200);
        appointmentTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        appointmentTable.getColumnModel().getColumn(2).setPreferredWidth(150);
        appointmentTable.getColumnModel().getColumn(3).setPreferredWidth(150);
        
        JScrollPane scrollPane = new JScrollPane(appointmentTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        JButton closeButton = new JButton("Close");
        closeButton.setPreferredSize(new Dimension(150, 35));
        closeButton.addActionListener(e -> dispose());
        
        buttonPanel.add(closeButton);
        
        // Add panels to dialog
        add(titlePanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Loads all appointment data into the table
     */
    private void loadAppointmentData() {
        tableModel.setRowCount(0);
        for (Appointment appointment : appointments) {
            tableModel.addRow(new Object[]{
                appointment.getPatientName(),
                appointment.getDoctorName(),
                appointment.getDate(),
                appointment.getTime()
            });
        }
        
        if (tableModel.getRowCount() == 0) {
            tableModel.addRow(new Object[]{"No appointments scheduled", "", "", ""});
        }
    }
}

