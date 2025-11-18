package gui;

import models.Appointment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * DoctorAppointmentsDialog displays appointments for a specific doctor
 * Shows scheduled appointments to help avoid conflicts
 */
public class DoctorAppointmentsDialog extends JDialog {
    private JTable appointmentTable;
    private DefaultTableModel tableModel;
    private List<Appointment> appointments;
    private String doctorName;
    
    /**
     * Constructor initializes the doctor appointments dialog
     * @param parent The parent frame
     * @param appointments List of all appointments
     * @param doctorName Name of the doctor to filter appointments
     */
    public DoctorAppointmentsDialog(JFrame parent, List<Appointment> appointments, String doctorName) {
        super(parent, "Appointments History", true);
        this.appointments = appointments;
        this.doctorName = doctorName;
        
        setSize(700, 400);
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
        JLabel titleLabel = new JLabel("Appointments History - Dr. " + doctorName);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titlePanel.add(titleLabel);
        
        // Table panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create table
        String[] columnNames = {"Patient Name", "Appointment Date", "Appointment Time"};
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
        appointmentTable.getColumnModel().getColumn(0).setPreferredWidth(250);
        appointmentTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        appointmentTable.getColumnModel().getColumn(2).setPreferredWidth(200);
        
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
     * Loads appointment data for the specified doctor into the table
     */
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
        
        if (tableModel.getRowCount() == 0) {
            tableModel.addRow(new Object[]{"No appointments scheduled", "", ""});
        }
    }
}

