import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProfileManager extends JFrame {

    private CardLayout cardLayout;
    private JPanel mainPanel;

    public ProfileManager() {
        setTitle("Profile Manager");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.BLACK); // Set background color

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(Color.BLACK); // Set background color for the main panel

        // Create Profile Panel
        JPanel createProfilePanel = createProfilePanel();
        // Assign Profile to Machine Panel
        JPanel assignProfilePanel = assignProfilePanel();
        // Main Menu Panel
        JPanel menuPanel = createMenuPanel();

        // Add panels to main panel
        mainPanel.add(menuPanel, "Menu");
        mainPanel.add(createProfilePanel, "CreateProfile");
        mainPanel.add(assignProfilePanel, "AssignProfile");

        add(mainPanel);
        cardLayout.show(mainPanel, "Menu");
    }

    private JPanel createProfilePanel() {
        JPanel createProfilePanel = new JPanel();
        createProfilePanel.setLayout(new GridLayout(4, 2));
        createProfilePanel.setBackground(Color.BLACK); // Set background color

        createProfilePanel.add(createLabel("Username:"));
        JTextField usernameField = new JTextField();
        createProfilePanel.add(usernameField);

        createProfilePanel.add(createLabel("Login:"));
        JTextField loginField = new JTextField();
        createProfilePanel.add(loginField);

        JButton createButton = createStyledButton("Create Profile");
        createProfilePanel.add(createButton);

        createProfilePanel.add(new JLabel("")); // Empty label for spacing
        createButton.addActionListener(e -> {
            String username = usernameField.getText();
            String login = loginField.getText();
            // Add logic to create profile
            JOptionPane.showMessageDialog(ProfileManager.this, "Profile Created: " + username);
        });

        return createProfilePanel;
    }

    private JPanel assignProfilePanel() {
        JPanel assignProfilePanel = new JPanel();
        assignProfilePanel.setLayout(new GridLayout(5, 2));
        assignProfilePanel.setBackground(Color.BLACK); // Set background color

        assignProfilePanel.add(createLabel("Identifier:"));
        JTextField identifierField = new JTextField();
        assignProfilePanel.add(identifierField);

        assignProfilePanel.add(createLabel("Machine ID:"));
        JTextField machineIdField = new JTextField();
        assignProfilePanel.add(machineIdField);

        assignProfilePanel.add(createLabel("Permissions:"));
        JTextField permissionsField = new JTextField();
        assignProfilePanel.add(permissionsField);

        JButton assignButton = createStyledButton("Assign Profile");
        assignProfilePanel.add(assignButton);

        assignProfilePanel.add(new JLabel("")); // Empty label for spacing
        assignButton.addActionListener(e -> {
            String identifier = identifierField.getText();
            String machineId = machineIdField.getText();
            String permissions = permissionsField.getText();
            // Add logic to assign profile to machine
            JOptionPane.showMessageDialog(ProfileManager.this, "Profile Assigned to Machine ID: " + machineId);
        });

        return assignProfilePanel;
    }

    private JPanel createMenuPanel() {
        JPanel menuPanel = new JPanel();
        menuPanel.setBackground(Color.BLACK); // Set background color

        JButton createProfileButton = createStyledButton("Create Profile");
        JButton assignProfileButton = createStyledButton("Assign Profile to Machine");

        menuPanel.add(createProfileButton);
        menuPanel.add(assignProfileButton);

        createProfileButton.addActionListener(e -> cardLayout.show(mainPanel, "CreateProfile"));
        assignProfileButton.addActionListener(e -> cardLayout.show(mainPanel, "AssignProfile"));

        return menuPanel;
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(Color.BLACK);
        button.setForeground(Color.CYAN);
        button.setBorder(BorderFactory.createLineBorder(Color.CYAN, 2));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.CYAN); // Set label text color
        return label;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ProfileManager profileManager = new ProfileManager();
            profileManager.setVisible(true);
        });
    }
}