package views;

import controllers.ParkingController;
import models.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MainDashboard extends JFrame {
    private ParkingController controller;
    private JPanel mainContentPanel;
    private CardLayout cardLayout;

    // Brand Colors
    private final Color primaryColor = new Color(41, 128, 185); // Blue
    private final Color sidebarColor = new Color(44, 62, 80); // Dark Blue/Grey
    private final Color sidebarHoverColor = new Color(52, 73, 94);
    private final Color bgColor = new Color(236, 240, 241); // Light Grey Background
    private final Color cardBgColor = Color.WHITE;
    private final Color textColor = new Color(44, 62, 80);
    private final Color accentSuccess = new Color(39, 174, 96); // Green
    private final Color accentDanger = new Color(231, 76, 60); // Red
    
    // Fonts
    private final Font h1Font = new Font("Segoe UI", Font.BOLD, 28);
    private final Font h2Font = new Font("Segoe UI", Font.BOLD, 18);
    private final Font regularFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);

    public MainDashboard(ParkingController controller) {
        this.controller = controller;

        setTitle("Smart Park - Parking Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(bgColor);

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(sidebarColor);
        sidebar.setPreferredSize(new Dimension(220, getHeight()));
        sidebar.setBorder(new EmptyBorder(20, 0, 0, 0));

        // Logo/Title in Sidebar
        JLabel logoLabel = new JLabel(" SMART PARK ");
        logoLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        logoLabel.setForeground(Color.WHITE);
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        logoLabel.setBorder(new EmptyBorder(20, 10, 40, 10));
        sidebar.add(logoLabel);

        // Main Content Area with CardLayout
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        mainContentPanel.setBackground(bgColor);
        mainContentPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Add views to main logic
        mainContentPanel.add(createParkPanel(), "PARK");
        mainContentPanel.add(createExitPanel(), "EXIT");
        mainContentPanel.add(createSlotsPanel(), "SLOTS");
        mainContentPanel.add(createSearchPanel(), "SEARCH");

        // Sidebar Navigation Buttons
        String[] menuItems = {"Park Vehicle", "Exit Vehicle", "View Slots", "Search"};
        String[] menuKeys = {"PARK", "EXIT", "SLOTS", "SEARCH"};

        for (int i = 0; i < menuItems.length; i++) {
            JButton btn = createSidebarButton(menuItems[i]);
            String key = menuKeys[i];
            btn.addActionListener(e -> cardLayout.show(mainContentPanel, key));
            sidebar.add(btn);
            sidebar.add(Box.createRigidArea(new Dimension(0, 5)));
        }

        add(sidebar, BorderLayout.WEST);
        add(mainContentPanel, BorderLayout.CENTER);
    }

    private JButton createSidebarButton(String text) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(220, 45));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setBackground(sidebarColor);
        button.setForeground(Color.WHITE);
        button.setFont(buttonFont);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(new EmptyBorder(0, 30, 0, 0));

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(sidebarHoverColor);
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(sidebarColor);
            }
        });

        return button;
    }

    private JPanel createCardBase(String titleText) {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setBackground(cardBgColor);
        panel.setBorder(new EmptyBorder(30, 40, 30, 40));

        // Add a nice subtle line border around the card
        panel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(223, 230, 233), 1, true),
            new EmptyBorder(30, 40, 30, 40)
        ));

        JLabel title = new JLabel(titleText);
        title.setFont(h1Font);
        title.setForeground(textColor);
        panel.add(title, BorderLayout.NORTH);
        
        return panel;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(15);
        field.setFont(regularFont);
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(189, 195, 199), 1),
            new EmptyBorder(8, 10, 8, 10)
        ));
        return field;
    }

    private JComboBox<VehicleType> createStyledComboBox() {
        JComboBox<VehicleType> combo = new JComboBox<>(VehicleType.values());
        combo.setFont(regularFont);
        combo.setBackground(Color.WHITE);
        return combo;
    }

    private JButton createActionBtn(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(buttonFont);
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 40));
        
        // Add minimal hover brightness logic
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                btn.setBackground(bg.brighter());
            }
            public void mouseExited(MouseEvent evt) {
                btn.setBackground(bg);
            }
        });
        return btn;
    }

    private JPanel createParkPanel() {
        JPanel base = createCardBase("Register Vehicle Entry");

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(cardBgColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 20, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        JLabel plateLabel = new JLabel("Vehicle Plate No.");
        plateLabel.setFont(h2Font);
        plateLabel.setForeground(textColor);
        JTextField plateField = createStyledTextField();

        JLabel typeLabel = new JLabel("Vehicle Type");
        typeLabel.setFont(h2Font);
        typeLabel.setForeground(textColor);
        JComboBox<VehicleType> typeCombo = createStyledComboBox();

        JButton parkButton = createActionBtn("Allocate Slot", primaryColor);

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(plateLabel, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(plateField, gbc);
        
        gbc.gridx = 1; gbc.gridy = 0; formPanel.add(typeLabel, gbc);
        gbc.gridx = 1; gbc.gridy = 1; formPanel.add(typeCombo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; 
        gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.CENTER;
        formPanel.add(parkButton, gbc);

        base.add(formPanel, BorderLayout.CENTER);

        parkButton.addActionListener((ActionEvent e) -> {
            String plate = plateField.getText().trim();
            if (plate.isEmpty()) {
                showMsg("Plate number is required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            VehicleType type = (VehicleType) typeCombo.getSelectedItem();
            Vehicle vehicle = null;
            switch (type) {
                case CAR: vehicle = new Car(plate); break;
                case BIKE: vehicle = new Bike(plate); break;
                case TRUCK: vehicle = new Truck(plate); break;
            }

            Ticket ticket = controller.parkVehicle(vehicle);
            if (ticket != null) {
                showHtmlMsg(
                    "<b>Vehicle Parked Successfully!</b><br/><br/>" +
                    "Plate: <font size='4'>" + plate + "</font><br/>" +
                    "Allocated Slot: <font size='4' color='green'>" + ticket.getSlot().getSlotId() + "</font> (" + ticket.getSlot().getSlotType() + ")<br/>" +
                    "Ticket #: " + ticket.getTicketId(),
                    "Success", JOptionPane.INFORMATION_MESSAGE
                );
                plateField.setText("");
            } else {
                showMsg("Parking is full for this vehicle type.", "Capacity Full", JOptionPane.WARNING_MESSAGE);
            }
        });

        return base;
    }

    private JPanel createExitPanel() {
        JPanel base = createCardBase("Process Vehicle Exit");

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(cardBgColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 20, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel plateLabel = new JLabel("Scan or Enter Plate No.");
        plateLabel.setFont(h2Font);
        plateLabel.setForeground(textColor);
        JTextField plateField = createStyledTextField();

        JButton exitButton = createActionBtn("Process Checkout", accentDanger);

        gbc.gridx = 0; gbc.gridy = 0; formPanel.add(plateLabel, gbc);
        gbc.gridx = 0; gbc.gridy = 1; formPanel.add(plateField, gbc);
        gbc.gridx = 0; gbc.gridy = 2; 
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(exitButton, gbc);

        base.add(formPanel, BorderLayout.CENTER);

        exitButton.addActionListener((ActionEvent e) -> {
            String plate = plateField.getText().trim();
            if (plate.isEmpty()) {
                showMsg("Plate number is required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Ticket ticket = controller.exitVehicle(plate);
            if (ticket != null) {
                showHtmlMsg(
                    "<b>Checkout Complete</b><br/><br/>" +
                    "Vehicle: " + plate + "<br/>" +
                    "In: " + ticket.getEntryTime().format(DateTimeFormatter.ofPattern("HH:mm")) + "<br/>" +
                    "Out: " + ticket.getExitTime().format(DateTimeFormatter.ofPattern("HH:mm")) + "<br/><br/>" +
                    "<b>Total Fee: <font size='5' color='red'>₹" + ticket.getParkingFee() + "</font></b>",
                    "Receipt", JOptionPane.INFORMATION_MESSAGE
                );
                plateField.setText("");
            } else {
                showMsg("Vehicle not found in the system.", "Not Found", JOptionPane.WARNING_MESSAGE);
            }
        });

        return base;
    }

    private JPanel createSlotsPanel() {
        JPanel base = createCardBase("Live Slot Availability");

        JPanel topP = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topP.setBackground(cardBgColor);
        JButton refreshButton = createActionBtn("Refresh Data", primaryColor);
        topP.add(refreshButton);
        base.add(topP, BorderLayout.NORTH);

        String[] cols = {"Slot #", "Size", "Status", "Vehicle Plate"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        
        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(regularFont);
        table.setSelectionBackground(new Color(189, 224, 254));
        table.setSelectionForeground(textColor);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));

        JTableHeader header = table.getTableHeader();
        header.setFont(buttonFont);
        header.setBackground(new Color(241, 242, 246));
        header.setForeground(textColor);
        header.setPreferredSize(new Dimension(100, 35));

        // Custom renderer for status coloring
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 249, 250));
                }
                if (column == 2) { // Status column
                    if ("Occupied".equals(value)) c.setForeground(accentDanger);
                    else c.setForeground(accentSuccess);
                    setFont(buttonFont);
                } else {
                    setForeground(textColor);
                    setFont(regularFont);
                }
                setBorder(new EmptyBorder(0, 10, 0, 10)); // Add some padding inside cells
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(new LineBorder(new Color(223, 230, 233), 1));
        scrollPane.getViewport().setBackground(Color.WHITE);
        base.add(scrollPane, BorderLayout.CENTER);

        // Fetch action
        Runnable fetchSlots = () -> {
            model.setRowCount(0);
            List<ParkingSlot> slots = controller.getAllSlots();
            for (ParkingSlot slot : slots) {
                String status = slot.isOccupied() ? "Occupied" : "Available";
                String vehiclePlate = slot.isOccupied() ? slot.getParkedVehicle().getPlateNumber() : "-";
                model.addRow(new Object[]{"P-" + slot.getSlotId(), slot.getSlotType(), status, vehiclePlate});
            }
        };

        refreshButton.addActionListener(e -> fetchSlots.run());
        fetchSlots.run(); // Initial fetch

        return base;
    }

    private JPanel createSearchPanel() {
        JPanel base = createCardBase("Locate Vehicle");

        JPanel searchTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        searchTop.setBackground(cardBgColor);
        
        JLabel lbl = new JLabel("Enter Plate Number:");
        lbl.setFont(h2Font);
        JTextField plateField = createStyledTextField();
        JButton searchButton = createActionBtn("Search", primaryColor);
        
        searchTop.add(lbl);
        searchTop.add(plateField);
        searchTop.add(searchButton);
        
        base.add(searchTop, BorderLayout.NORTH);

        JTextArea resultArea = new JTextArea();
        resultArea.setFont(new Font("Consolas", Font.PLAIN, 16));
        resultArea.setEditable(false);
        resultArea.setMargin(new Insets(20, 20, 20, 20));
        resultArea.setBackground(new Color(248, 249, 250));
        resultArea.setBorder(new LineBorder(new Color(223, 230, 233)));
        
        base.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        searchButton.addActionListener(e -> {
            String plate = plateField.getText().trim();
            if(plate.isEmpty()) return;
            
            Ticket ticket = controller.searchVehicle(plate);
            if (ticket != null) {
                String result = String.format(
                    "✓ Vehicle Found Active in System\n" +
                    "----------------------------------------\n" +
                    "Plate Number : %s (%s)\n" +
                    "Ticket ID    : %s\n" +
                    "Parking Slot : P-%d [%s]\n" +
                    "Entered At   : %s\n" +
                    "----------------------------------------",
                    plate, ticket.getVehicle().getVehicleType(),
                    ticket.getTicketId(),
                    ticket.getSlot().getSlotId(), ticket.getSlot().getSlotType(),
                    ticket.getEntryTime().format(DateTimeFormatter.ofPattern("MMM dd, yyyy - HH:mm:ss"))
                );
                resultArea.setText(result);
            } else {
                resultArea.setText("✕ Vehicle not found or has already exited the facility.");
            }
        });

        return base;
    }

    // Helper to show styled message boxes
    private void showMsg(String text, String title, int type) {
        JOptionPane.showMessageDialog(this, text, title, type);
    }
    
    private void showHtmlMsg(String htmlText, String title, int type) {
        JOptionPane.showMessageDialog(this, "<html><font face='Segoe UI'>" + htmlText + "</font></html>", title, type);
    }
}
