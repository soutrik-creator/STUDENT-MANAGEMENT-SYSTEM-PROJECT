package gui;

import core.Student;
import core.StudentManager;
import core.userservice;
import core.user;
import core.GradeCalculator;
import core.Studentmarks;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;
import java.text.DecimalFormat;
import java.util.ArrayList;

/**
 * The GUI class acts as the single entry file for the entire user interface.
 * By keeping the GUI strictly in this separate file, you can treat it as a "black box" 
 * for UI presentation and show your professors the clean core Java files (Student, StudentManager).
 * 
 * Implements a modern dark theme layout, login routing, statistics tracking, real-time search,
 * and a student database manager using JTable and custom forms.
 */
public class GUI extends JFrame {
    private CardLayout cardLayout;
    private JPanel containerPanel;

    // References to core business managers
    private StudentManager studentManager;
    private userservice userService;

    // UI screen references
    private LoginPanel loginPanel;
    private DashboardPanel dashboardPanel;

    public GUI(StudentManager studentManager, userservice userService) {
        this.studentManager = studentManager;
        this.userService = userService;

        // Configure central frame settings
        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1150, 700);
        setMinimumSize(new Dimension(1000, 600));
        setLocationRelativeTo(null); // Center the application window on screen

        // Setup CardLayout to manage multiple screens
        cardLayout = new CardLayout();
        containerPanel = new JPanel(cardLayout);

        // Build GUI panels
        loginPanel = new LoginPanel();
        dashboardPanel = new DashboardPanel();

        // Add panels to the CardLayout container
        containerPanel.add(loginPanel, "LOGIN");
        containerPanel.add(dashboardPanel, "DASHBOARD");

        // Display login page first
        cardLayout.show(containerPanel, "LOGIN");

        add(containerPanel);
    }

    /**
     * Inner class representing the beautiful, modern dark Login Page.
     */
    private class LoginPanel extends JPanel {
        private JTextField usernameField;
        private JPasswordField passwordField;
        private JLabel loginErrorLabel;

        // Register fields
        private JTextField regUsernameField;
        private JTextField regEmailField;
        private JPasswordField regPasswordField;
        private JLabel registerErrorLabel;

        private CardLayout loginCardLayout;
        private JPanel cardPanel;

        // Visual design color tokens
        private final Color COLOR_BG = new Color(15, 23, 42);       // Deep Slate
        private final Color COLOR_CARD = new Color(30, 41, 59);     // Medium Slate
        private final Color COLOR_PRIMARY = new Color(37, 99, 235); // Sleek Royal Blue
        private final Color COLOR_TEXT_P = new Color(241, 245, 249); // White Slate
        private final Color COLOR_TEXT_S = new Color(148, 163, 184); // Muted Slate
        private final Color COLOR_INPUT_BG = new Color(51, 65, 85);  // Light Slate
        private final Color COLOR_SUCCESS = new Color(22, 163, 74);  // Sleek Green

        public LoginPanel() {
            setLayout(new GridBagLayout());
            setBackground(COLOR_BG);

            // Centered glassmorphic card
            loginCardLayout = new CardLayout();
            cardPanel = new JPanel(loginCardLayout) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(COLOR_CARD);
                    g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 16, 16));
                    g2.dispose();
                }
            };
            cardPanel.setOpaque(false);
            cardPanel.setPreferredSize(new Dimension(380, 520)); // Sleek dimension supporting both views

            // Create Sign In and Register Panels
            JPanel signInCard = createSignInCard();
            JPanel registerCard = createRegisterCard();

            cardPanel.add(signInCard, "SIGN_IN");
            cardPanel.add(registerCard, "REGISTER");

            // Display sign-in view first
            loginCardLayout.show(cardPanel, "SIGN_IN");

            add(cardPanel);
        }

        private JPanel createSignInCard() {
            JPanel panel = new JPanel();
            panel.setOpaque(false);
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(new EmptyBorder(35, 35, 35, 35));

            // Logo circle with 'S' icon
            JPanel logoPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(COLOR_PRIMARY);
                    g2.fillOval(0, 0, 50, 50);
                    g2.setColor(Color.WHITE);
                    g2.setFont(new Font("Segoe UI", Font.BOLD, 22));
                    FontMetrics fm = g2.getFontMetrics();
                    int x = (50 - fm.stringWidth("S")) / 2;
                    int y = ((50 - fm.getHeight()) / 2) + fm.getAscent();
                    g2.drawString("S", x, y);
                    g2.dispose();
                }
            };
            logoPanel.setOpaque(false);
            logoPanel.setMaximumSize(new Dimension(50, 50));
            logoPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Welcome Text
            JLabel titleLabel = new JLabel("ADMIN PORTAL");
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
            titleLabel.setForeground(COLOR_TEXT_P);
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel subtitleLabel = new JLabel("Sign in to manage student records");
            subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            subtitleLabel.setForeground(COLOR_TEXT_S);
            subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Input Fields
            JLabel usernameLabel = new JLabel("Enter Email Address");
            usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            usernameLabel.setForeground(COLOR_TEXT_S);
            usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            usernameField = new JTextField(15);
            styleInputField(usernameField);
            usernameField.setText("admin@stupro.com"); // Pre-populated for easy testing
            usernameField.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel passwordLabel = new JLabel("Enter Password");
            passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            passwordLabel.setForeground(COLOR_TEXT_S);
            passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            passwordField = new JPasswordField(15);
            styleInputField(passwordField);
            passwordField.setText("admin"); // Pre-populated for easy testing
            passwordField.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Error Message Indicator
            loginErrorLabel = new JLabel("Please Check !!! ");
            loginErrorLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            loginErrorLabel.setForeground(new Color(239, 68, 68)); // Elegant Red
            loginErrorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Action Sign-in Button
            JButton loginButton = new JButton("Sign In") {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    if (getModel().isPressed()) {
                        g2.setColor(COLOR_PRIMARY.darker());
                    } else if (getModel().isRollover()) {
                        g2.setColor(COLOR_PRIMARY.brighter());
                    } else {
                        g2.setColor(COLOR_PRIMARY);
                    }
                    g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 8, 8));
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            loginButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            loginButton.setForeground(Color.WHITE);
            loginButton.setFocusPainted(false);
            loginButton.setContentAreaFilled(false);
            loginButton.setBorderPainted(false);
            loginButton.setOpaque(false);
            loginButton.setMaximumSize(new Dimension(320, 40));
            loginButton.setPreferredSize(new Dimension(320, 40));
            loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Toggle Link Button
            JButton toRegisterBtn = new JButton("Don't have an account? Register") {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                }
            };
            toRegisterBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            toRegisterBtn.setForeground(COLOR_PRIMARY);
            toRegisterBtn.setFocusPainted(false);
            toRegisterBtn.setContentAreaFilled(false);
            toRegisterBtn.setBorderPainted(false);
            toRegisterBtn.setOpaque(false);
            toRegisterBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            toRegisterBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Bind Events
            loginButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    performLogin();
                }
            });

            passwordField.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    performLogin();
                }
            });

            toRegisterBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    loginErrorLabel.setText(" ");
                    registerErrorLabel.setText(" ");
                    loginCardLayout.show(cardPanel, "REGISTER");
                }
            });

            // Layout Assembly
            panel.add(logoPanel);
            panel.add(Box.createVerticalStrut(10));
            panel.add(titleLabel);
            panel.add(Box.createVerticalStrut(4));
            panel.add(subtitleLabel);
            panel.add(Box.createVerticalStrut(20));
            panel.add(usernameLabel);
            panel.add(Box.createVerticalStrut(5));
            panel.add(usernameField);
            panel.add(Box.createVerticalStrut(12));
            panel.add(passwordLabel);
            panel.add(Box.createVerticalStrut(5));
            panel.add(passwordField);
            panel.add(Box.createVerticalStrut(8));
            panel.add(loginErrorLabel);
            panel.add(Box.createVerticalStrut(10));
            panel.add(loginButton);
            panel.add(Box.createVerticalStrut(10));
            panel.add(toRegisterBtn);

            return panel;
        }

        private JPanel createRegisterCard() {
            JPanel panel = new JPanel();
            panel.setOpaque(false);
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBorder(new EmptyBorder(30, 35, 30, 35));

            // Logo circle with 'R' icon
            JPanel logoPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(COLOR_SUCCESS);
                    g2.fillOval(0, 0, 50, 50);
                    g2.setColor(Color.WHITE);
                    g2.setFont(new Font("Segoe UI", Font.BOLD, 22));
                    FontMetrics fm = g2.getFontMetrics();
                    int x = (50 - fm.stringWidth("R")) / 2;
                    int y = ((50 - fm.getHeight()) / 2) + fm.getAscent();
                    g2.drawString("R", x, y);
                    g2.dispose();
                }
            };
            logoPanel.setOpaque(false);
            logoPanel.setMaximumSize(new Dimension(50, 50));
            logoPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Welcome Text
            JLabel titleLabel = new JLabel("REGISTER ACCOUNT");
            titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
            titleLabel.setForeground(COLOR_TEXT_P);
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel subtitleLabel = new JLabel("Create a new administrator account");
            subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            subtitleLabel.setForeground(COLOR_TEXT_S);
            subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Input Fields
            JLabel usernameLabel = new JLabel("Choose Username");
            usernameLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
            usernameLabel.setForeground(COLOR_TEXT_S);
            usernameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            regUsernameField = new JTextField(15);
            styleInputField(regUsernameField);
            regUsernameField.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel emailLabel = new JLabel("Enter Email Address");
            emailLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
            emailLabel.setForeground(COLOR_TEXT_S);
            emailLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            regEmailField = new JTextField(15);
            styleInputField(regEmailField);
            regEmailField.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel passwordLabel = new JLabel("Choose Password");
            passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
            passwordLabel.setForeground(COLOR_TEXT_S);
            passwordLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            regPasswordField = new JPasswordField(15);
            styleInputField(regPasswordField);
            regPasswordField.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Error Message Indicator
            registerErrorLabel = new JLabel(" ");
            registerErrorLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            registerErrorLabel.setForeground(new Color(239, 68, 68)); // Elegant Red
            registerErrorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Action Register Button
            JButton registerButton = new JButton("Register") {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    if (getModel().isPressed()) {
                        g2.setColor(COLOR_SUCCESS.darker());
                    } else if (getModel().isRollover()) {
                        g2.setColor(COLOR_SUCCESS.brighter());
                    } else {
                        g2.setColor(COLOR_SUCCESS);
                    }
                    g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 8, 8));
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            registerButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
            registerButton.setForeground(Color.WHITE);
            registerButton.setFocusPainted(false);
            registerButton.setContentAreaFilled(false);
            registerButton.setBorderPainted(false);
            registerButton.setOpaque(false);
            registerButton.setMaximumSize(new Dimension(320, 40));
            registerButton.setPreferredSize(new Dimension(320, 40));
            registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Toggle Link Button
            JButton toSignInBtn = new JButton("Already have an account? Sign In") {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                }
            };
            toSignInBtn.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            toSignInBtn.setForeground(COLOR_PRIMARY);
            toSignInBtn.setFocusPainted(false);
            toSignInBtn.setContentAreaFilled(false);
            toSignInBtn.setBorderPainted(false);
            toSignInBtn.setOpaque(false);
            toSignInBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
            toSignInBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Bind Events
            registerButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    performRegister();
                }
            });

            toSignInBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    loginErrorLabel.setText(" ");
                    registerErrorLabel.setText(" ");
                    loginCardLayout.show(cardPanel, "SIGN_IN");
                }
            });

            // Layout Assembly
            panel.add(logoPanel);
            panel.add(Box.createVerticalStrut(10));
            panel.add(titleLabel);
            panel.add(Box.createVerticalStrut(4));
            panel.add(subtitleLabel);
            panel.add(Box.createVerticalStrut(15));
            panel.add(usernameLabel);
            panel.add(Box.createVerticalStrut(5));
            panel.add(regUsernameField);
            panel.add(Box.createVerticalStrut(10));
            panel.add(emailLabel);
            panel.add(Box.createVerticalStrut(5));
            panel.add(regEmailField);
            panel.add(Box.createVerticalStrut(10));
            panel.add(passwordLabel);
            panel.add(Box.createVerticalStrut(5));
            panel.add(regPasswordField);
            panel.add(Box.createVerticalStrut(8));
            panel.add(registerErrorLabel);
            panel.add(Box.createVerticalStrut(10));
            panel.add(registerButton);
            panel.add(Box.createVerticalStrut(10));
            panel.add(toSignInBtn);

            return panel;
        }

        private void styleInputField(JTextField field) {
            field.setBackground(COLOR_INPUT_BG);
            field.setForeground(COLOR_TEXT_P);
            field.setCaretColor(COLOR_TEXT_P);
            field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(71, 85, 105), 1),
                    BorderFactory.createEmptyBorder(6, 12, 6, 12)
            ));
            field.setMaximumSize(new Dimension(320, 36));
            field.setPreferredSize(new Dimension(320, 36));
        }

        private void performLogin() {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                loginErrorLabel.setForeground(new Color(239, 68, 68));
                loginErrorLabel.setText("Please enter both email and password.");
                return;
            }

            // Using the student's exact userservice login mechanism
            String result = userService.loginuser(username, password);
            if (result.equalsIgnoreCase("Login Successful")) {
                loginErrorLabel.setText(" ");
                dashboardPanel.refreshData(); // Pre-load data in table
                cardLayout.show(containerPanel, "DASHBOARD");
            } else {
                loginErrorLabel.setForeground(new Color(239, 68, 68));
                loginErrorLabel.setText(result); // Displays their custom return string!
            }
        }

        private void performRegister() {
            String username = regUsernameField.getText().trim();
            String email = regEmailField.getText().trim();
            String password = new String(regPasswordField.getPassword());

            if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
                registerErrorLabel.setForeground(new Color(239, 68, 68));
                registerErrorLabel.setText("All fields are required for registration.");
                return;
            }

            // Using the student's exact userservice register mechanism
            String result = userService.registeruser(username, password, email);
            if (result.equalsIgnoreCase("Registration Successful")) {
                registerErrorLabel.setForeground(COLOR_SUCCESS);
                registerErrorLabel.setText(result);

                // Clear sign-up form fields
                regUsernameField.setText("");
                regEmailField.setText("");
                regPasswordField.setText("");

                // Dynamic and sleek transition back to Sign In view
                Timer transitionTimer = new Timer(1500, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        usernameField.setText(email); // Autofill their newly registered email!
                        passwordField.setText("");
                        loginErrorLabel.setForeground(COLOR_SUCCESS);
                        loginErrorLabel.setText("Registration complete! Please sign in.");
                        registerErrorLabel.setText(" ");
                        loginCardLayout.show(cardPanel, "SIGN_IN");
                    }
                });
                transitionTimer.setRepeats(false);
                transitionTimer.start();
            } else {
                registerErrorLabel.setForeground(new Color(239, 68, 68));
                registerErrorLabel.setText(result); // Displays their custom error message!
            }
        }
    }

    /**
     * Inner class representing the professional Records Dashboard.
     */
    private class DashboardPanel extends JPanel {
        private JTable studentTable;
        private DefaultTableModel tableModel;
        private JTextField searchField;
        private JComboBox<String> deptComboBox;
        private JComboBox<String> yearComboBox;
        private boolean isUpdatingDeptComboBox = false;

        // Details Form Inputs
        private JTextField idField;
        private JTextField nameField;
        private JTextField ageField;
        private JTextField courseField;
        private JTextField yearField;

        // Card Layout for Right Panel & Panels
        private CardLayout rightCardLayout;
        private JPanel rightPanel;
        private JPanel editorFormPanel;
        private JPanel studentMarksPanel;

        // Student Marks UI components
        private JLabel selectedStudentLabel;
        private JTextField marksSubjectField;
        private JTextField marksValueField;
        private JTable marksTable;
        private DefaultTableModel marksTableModel;
        private JLabel marksTotalLabel;
        private JLabel marksAverageLabel;
        private JLabel marksCgpaLabel;
        private JLabel marksOverallGradeLabel;
        private JLabel marksStandingLabel;
        private JButton addMarkBtn;
        private JButton removeMarkBtn;
        private JButton applyMarksCgpaBtn;

        // Statistics labels
        private JLabel totalStudentsVal;
        private JLabel avgAttendanceVal;

        // Style parameters
        private final Color COLOR_BG = new Color(15, 23, 42);
        private final Color COLOR_CARD = new Color(30, 41, 59);
        private final Color COLOR_PRIMARY = new Color(37, 99, 235);
        private final Color COLOR_DANGER = new Color(220, 38, 38);
        private final Color COLOR_SUCCESS = new Color(22, 163, 74);
        private final Color COLOR_TEXT_P = new Color(241, 245, 249);
        private final Color COLOR_TEXT_S = new Color(148, 163, 184);
        private final Color COLOR_INPUT_BG = new Color(51, 65, 85);
        private final Color COLOR_BORDER = new Color(71, 85, 105);

        public DashboardPanel() {
            setLayout(new BorderLayout(15, 15));
            setBackground(COLOR_BG);
            setBorder(new EmptyBorder(20, 20, 20, 20));

            initHeader();
            initWorkspace();
            updateDepartmentComboBox();
        }

        /**
         * Top Panel containing application titles, stats counters, and sign-out action.
         */
        private void initHeader() {
            JPanel headerPanel = new JPanel(new BorderLayout(20, 10));
            headerPanel.setOpaque(false);

            // Logo & Title block container
            JPanel headerLeft = new JPanel();
            headerLeft.setLayout(new BoxLayout(headerLeft, BoxLayout.X_AXIS));
            headerLeft.setOpaque(false);

            // Add dynamically-clipped Circular Logo
            CircularLogoPanel logoPanel = new CircularLogoPanel("assets/logo.png", 55);
            logoPanel.setAlignmentY(Component.CENTER_ALIGNMENT);
            headerLeft.add(logoPanel);

            headerLeft.add(Box.createHorizontalStrut(15));

            // Title & Subtitle block
            JPanel titleBlock = new JPanel();
            titleBlock.setLayout(new BoxLayout(titleBlock, BoxLayout.Y_AXIS));
            titleBlock.setOpaque(false);
            titleBlock.setAlignmentY(Component.CENTER_ALIGNMENT);

            JLabel mainTitle = new JLabel("JIS COLLAGE OF ENGINEERING");
            mainTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
            mainTitle.setForeground(COLOR_TEXT_P);

            JLabel subTitle = new JLabel("Student Management System | Student Portal");
            subTitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            subTitle.setForeground(COLOR_TEXT_S);

            titleBlock.add(mainTitle);
            titleBlock.add(Box.createVerticalStrut(4));
            titleBlock.add(subTitle);
            
            headerLeft.add(titleBlock);
            headerPanel.add(headerLeft, BorderLayout.WEST);

            // Stats KPI Cards Block
            JPanel kpiContainer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
            kpiContainer.setOpaque(false);

            totalStudentsVal = new JLabel("0");
            kpiContainer.add(createKpiCard("TOTAL STUDENTS", totalStudentsVal, new Color(59, 130, 246)));

            avgAttendanceVal = new JLabel("0.0%");
            kpiContainer.add(createKpiCard("AVG ATTENDANCE", avgAttendanceVal, new Color(16, 185, 129)));

            // Logout Button
            JButton logoutBtn = new JButton("Sign Out") {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    if (getModel().isPressed()) {
                        g2.setColor(COLOR_DANGER.darker());
                    } else if (getModel().isRollover()) {
                        g2.setColor(COLOR_DANGER.brighter());
                    } else {
                        g2.setColor(COLOR_DANGER);
                    }
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            logoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            logoutBtn.setForeground(Color.WHITE);
            logoutBtn.setFocusPainted(false);
            logoutBtn.setContentAreaFilled(false);
            logoutBtn.setBorderPainted(false);
            logoutBtn.setPreferredSize(new Dimension(95, 36));
            logoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            logoutBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    cardLayout.show(containerPanel, "LOGIN"); // Route back to login
                }
            });

            JPanel rightBox = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 8));
            rightBox.setOpaque(false);
            rightBox.add(kpiContainer);
            rightBox.add(logoutBtn);

            headerPanel.add(rightBox, BorderLayout.EAST);
            add(headerPanel, BorderLayout.NORTH);
        }

        private JPanel createKpiCard(String title, JLabel valueLabel, Color accentColor) {
            JPanel card = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(COLOR_CARD);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                    g2.setColor(accentColor);
                    g2.fillRoundRect(0, 0, 6, getHeight(), 12, 12);
                    g2.fillRect(3, 0, 3, getHeight());
                    g2.dispose();
                }
            };
            card.setOpaque(false);
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setPreferredSize(new Dimension(160, 56));
            card.setBorder(new EmptyBorder(10, 18, 10, 10));

            JLabel titleLbl = new JLabel(title);
            titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
            titleLbl.setForeground(COLOR_TEXT_S);

            valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
            valueLabel.setForeground(COLOR_TEXT_P);

            card.add(titleLbl);
            card.add(Box.createVerticalStrut(2));
            card.add(valueLabel);

            return card;
        }

        /**
         * Center Panel housing dynamic search, scrollable table (left), and input editor form (right).
         */
        private void initWorkspace() {
            JPanel workspace = new JPanel(new GridBagLayout());
            workspace.setOpaque(false);
            GridBagConstraints gbc = new GridBagConstraints();

            // --- LEFT COLUMN: Search & Table ---
            JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
            leftPanel.setOpaque(false);

            // Live Search Panel
            JPanel searchPanel = new JPanel(new BorderLayout(10, 0));
            searchPanel.setOpaque(false);

            JLabel searchLabel = new JLabel("Search: ");
            searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
            searchLabel.setForeground(COLOR_TEXT_P);

            searchField = new JTextField();
            searchField.setBackground(COLOR_INPUT_BG);
            searchField.setForeground(COLOR_TEXT_P);
            searchField.setCaretColor(COLOR_TEXT_P);
            searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            searchField.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_BORDER, 1),
                    BorderFactory.createEmptyBorder(6, 10, 6, 10)
            ));
            // Bind listener for real-time keypress filtering
            searchField.getDocument().addDocumentListener(new DocumentListener() {
                @Override
                public void insertUpdate(DocumentEvent e) { filterTable(); }
                @Override
                public void removeUpdate(DocumentEvent e) { filterTable(); }
                @Override
                public void changedUpdate(DocumentEvent e) { filterTable(); }
            });

            searchPanel.add(searchLabel, BorderLayout.WEST);
            searchPanel.add(searchField, BorderLayout.CENTER);

            // Department dynamic filter dropdown
            JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
            filterPanel.setOpaque(false);

            JLabel deptFilterLabel = new JLabel("Department: ");
            deptFilterLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
            deptFilterLabel.setForeground(COLOR_TEXT_P);

            deptComboBox = new JComboBox<>();
            deptComboBox.setBackground(COLOR_INPUT_BG);
            deptComboBox.setForeground(COLOR_TEXT_P);
            deptComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            deptComboBox.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));
            // Ensure nice color contrast for dark theme in JComboBox popup list
            UIManager.put("ComboBox.background", COLOR_INPUT_BG);
            UIManager.put("ComboBox.foreground", COLOR_TEXT_P);
            UIManager.put("ComboBox.selectionBackground", COLOR_PRIMARY);
            UIManager.put("ComboBox.selectionForeground", COLOR_TEXT_P);
            deptComboBox.setUI(new javax.swing.plaf.basic.BasicComboBoxUI() {
                @Override
                protected JButton createArrowButton() {
                    JButton btn = super.createArrowButton();
                    btn.setBackground(COLOR_INPUT_BG);
                    btn.setBorder(BorderFactory.createEmptyBorder());
                    return btn;
                }
            });

            deptComboBox.addItem("All Departments");
            deptComboBox.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (!isUpdatingDeptComboBox) {
                        filterTable();
                    }
                }
            });

            filterPanel.add(deptFilterLabel);
            filterPanel.add(deptComboBox);

            // Year filter dropdown
            JLabel yearFilterLabel = new JLabel("Year: ");
            yearFilterLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
            yearFilterLabel.setForeground(COLOR_TEXT_P);

            yearComboBox = new JComboBox<>();
            yearComboBox.setBackground(COLOR_INPUT_BG);
            yearComboBox.setForeground(COLOR_TEXT_P);
            yearComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            yearComboBox.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));
            yearComboBox.setUI(new javax.swing.plaf.basic.BasicComboBoxUI() {
                @Override
                protected JButton createArrowButton() {
                    JButton btn = super.createArrowButton();
                    btn.setBackground(COLOR_INPUT_BG);
                    btn.setBorder(BorderFactory.createEmptyBorder());
                    return btn;
                }
            });

            yearComboBox.addItem("All Years");
            yearComboBox.addItem("1");
            yearComboBox.addItem("2");
            yearComboBox.addItem("3");
            yearComboBox.addItem("4");

            yearComboBox.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    filterTable();
                }
            });

            filterPanel.add(yearFilterLabel);
            filterPanel.add(yearComboBox);

            searchPanel.add(filterPanel, BorderLayout.EAST);

            leftPanel.add(searchPanel, BorderLayout.NORTH);

            // Table Component creation
            String[] colNames = {"Student ID", "Name", "Age", "Department", "Year", "Attendance", "CGPA"};
            tableModel = new DefaultTableModel(colNames, 0) {
                @Override
                public boolean isCellEditable(int row, int col) { return false; }
            };

            studentTable = new JTable(tableModel);
            styleTable();

            JScrollPane tableScroll = new JScrollPane(studentTable);
            tableScroll.getViewport().setBackground(COLOR_CARD);
            tableScroll.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));
            leftPanel.add(tableScroll, BorderLayout.CENTER);

            // Click listener for row selections to load elements back into input form
            studentTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
                @Override
                public void valueChanged(ListSelectionEvent e) {
                    if (!e.getValueIsAdjusting()) {
                        loadSelectedRow();
                    }
                }
            });

            // --- RIGHT COLUMN: Container with CardLayout ---
            rightCardLayout = new CardLayout();
            rightPanel = new JPanel(rightCardLayout);
            rightPanel.setOpaque(false);

            // 1. Details Editor Card
            editorFormPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(COLOR_CARD);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                    g2.dispose();
                }
            };
            editorFormPanel.setOpaque(false);
            editorFormPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
            editorFormPanel.setLayout(new GridBagLayout());
            initFormFields(editorFormPanel);

            // 2. Student Marks Card
            studentMarksPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(COLOR_CARD);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                    g2.dispose();
                }
            };
            studentMarksPanel.setOpaque(false);
            studentMarksPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
            studentMarksPanel.setLayout(new GridBagLayout());
            initStudentMarksPanel(studentMarksPanel);

            rightPanel.add(editorFormPanel, "EDITOR");
            rightPanel.add(studentMarksPanel, "MARKS");
            rightCardLayout.show(rightPanel, "EDITOR");

            // Position components on grid
            gbc.fill = GridBagConstraints.BOTH;
            gbc.gridy = 0;
            gbc.weighty = 1.0;

            gbc.gridx = 0;
            gbc.weightx = 0.62;
            gbc.insets = new Insets(0, 0, 0, 15);
            workspace.add(leftPanel, gbc);

            gbc.gridx = 1;
            gbc.weightx = 0.38;
            gbc.insets = new Insets(0, 0, 0, 0);
            workspace.add(rightPanel, gbc);

            add(workspace, BorderLayout.CENTER);
        }

        private void styleTable() {
            studentTable.setBackground(COLOR_CARD);
            studentTable.setForeground(COLOR_TEXT_P);
            studentTable.setSelectionBackground(new Color(59, 130, 246, 100));
            studentTable.setSelectionForeground(COLOR_TEXT_P);
            studentTable.setRowHeight(32);
            studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            studentTable.setGridColor(COLOR_INPUT_BG);
            studentTable.setFillsViewportHeight(true);

            JTableHeader h = studentTable.getTableHeader();
            h.setPreferredSize(new Dimension(h.getWidth(), 36));
            h.setDefaultRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    label.setBackground(COLOR_INPUT_BG);
                    label.setForeground(COLOR_TEXT_P);
                    label.setFont(new Font("Segoe UI", Font.BOLD, 12));
                    label.setHorizontalAlignment(JLabel.CENTER);
                    label.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 2, 1, COLOR_BORDER),
                        BorderFactory.createEmptyBorder(5, 5, 5, 5)
                    ));
                    return label;
                }
            });

            DefaultTableCellRenderer center = new DefaultTableCellRenderer();
            center.setHorizontalAlignment(JLabel.CENTER);
            studentTable.getColumnModel().getColumn(0).setCellRenderer(center);
            studentTable.getColumnModel().getColumn(2).setCellRenderer(center);
            studentTable.getColumnModel().getColumn(4).setCellRenderer(center);
            studentTable.getColumnModel().getColumn(5).setCellRenderer(center);
            studentTable.getColumnModel().getColumn(6).setCellRenderer(center);
        }

        /**
         * Dynamic Input fields configuration inside editor.
         */
        private void initFormFields(JPanel panel) {
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(6, 4, 6, 4);

            JLabel title = new JLabel("STUDENT DETAILS EDITOR");
            title.setFont(new Font("Segoe UI", Font.BOLD, 15));
            title.setForeground(COLOR_TEXT_P);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            panel.add(title, gbc);

            JSeparator sep = new JSeparator();
            sep.setForeground(COLOR_BORDER);
            gbc.gridy = 1;
            panel.add(sep, gbc);

            gbc.gridwidth = 1;

            // Student ID (Primary Key)
            addInputRow(panel, "Student ID*", idField = new JTextField(), gbc, 2);

            // Name
            addInputRow(panel, "Full Name*", nameField = new JTextField(), gbc, 3);

            // Age
            addInputRow(panel, "Age*", ageField = new JTextField(), gbc, 4);

            // Department
            addInputRow(panel, "Department*", courseField = new JTextField(), gbc, 5);

            // Semester
            addInputRow(panel, "Year*", yearField = new JTextField(), gbc, 6);

            // --- CRUD CONTROL BUTTONS GRID ---
            JPanel buttons = new JPanel(new GridLayout(2, 2, 10, 10));
            buttons.setOpaque(false);

            JButton add = createButton("Add Record", COLOR_SUCCESS);
            add.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) { handleAdd(); }
            });

            JButton update = createButton("Update Record", COLOR_PRIMARY);
            update.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) { handleUpdate(); }
            });

            JButton delete = createButton("Delete Record", COLOR_DANGER);
            delete.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) { handleDelete(); }
            });

            JButton clear = createButton("Clear Form", COLOR_INPUT_BG);
            clear.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) { clearForm(); }
            });

            buttons.add(add);
            buttons.add(update);
            buttons.add(delete);
            buttons.add(clear);

            gbc.gridx = 0;
            gbc.gridy = 7;
            gbc.gridwidth = 2;
            gbc.weighty = 0.0;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(15, 4, 0, 4);
            panel.add(buttons, gbc);

            // Divider Separator
            JSeparator formDivider = new JSeparator();
            formDivider.setForeground(COLOR_BORDER);
            gbc.gridy = 8;
            gbc.insets = new Insets(15, 4, 15, 4);
            panel.add(formDivider, gbc);

            // prominent wide Mark Daily Attendance Button
            JButton markAttendanceBtn = createButton("Mark Daily Attendance", COLOR_PRIMARY);
            markAttendanceBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
            markAttendanceBtn.setPreferredSize(new Dimension(300, 40));
            markAttendanceBtn.setMaximumSize(new Dimension(320, 40));
            markAttendanceBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    showAttendanceDialog();
                }
            });
            gbc.gridx = 0;
            gbc.gridy = 9;
            gbc.gridwidth = 2;
            gbc.weighty = 0.0;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.anchor = GridBagConstraints.SOUTH;
            gbc.insets = new Insets(10, 4, 5, 4);
            panel.add(markAttendanceBtn, gbc);

            // prominent wide Student Marks Button
            JButton studentMarksBtn = createButton("Manage Student Marks", COLOR_SUCCESS);
            studentMarksBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
            studentMarksBtn.setPreferredSize(new Dimension(300, 40));
            studentMarksBtn.setMaximumSize(new Dimension(320, 40));
            studentMarksBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    rightCardLayout.show(rightPanel, "MARKS");
                    updateMarksPanel();
                }
            });
            gbc.gridx = 0;
            gbc.gridy = 10;
            gbc.gridwidth = 2;
            gbc.weighty = 0.0;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.anchor = GridBagConstraints.SOUTH;
            gbc.insets = new Insets(5, 4, 5, 4);
            panel.add(studentMarksBtn, gbc);

            // prominent wide ArrayList Insights Button
            JButton arrayListInsightsBtn = createButton("ArrayList vs Array Guide", COLOR_PRIMARY);
            arrayListInsightsBtn.setFont(new Font("Segoe UI", Font.BOLD, 13));
            arrayListInsightsBtn.setPreferredSize(new Dimension(300, 40));
            arrayListInsightsBtn.setMaximumSize(new Dimension(320, 40));
            arrayListInsightsBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    showArrayListInsightsDialog();
                }
            });
            gbc.gridx = 0;
            gbc.gridy = 11;
            gbc.gridwidth = 2;
            gbc.weighty = 1.0;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.anchor = GridBagConstraints.SOUTH;
            gbc.insets = new Insets(5, 4, 15, 4);
            panel.add(arrayListInsightsBtn, gbc);
        }

        private void addInputRow(JPanel panel, String text, JTextField field, GridBagConstraints gbc, int gridy) {
            gbc.gridy = gridy;
            gbc.weighty = 0.0;
            gbc.fill = GridBagConstraints.HORIZONTAL;

            JLabel label = new JLabel(text);
            label.setFont(new Font("Segoe UI", Font.BOLD, 11));
            label.setForeground(COLOR_TEXT_S);
            gbc.gridx = 0;
            gbc.gridwidth = 1;
            gbc.weightx = 0.3;
            panel.add(label, gbc);

            field.setBackground(COLOR_INPUT_BG);
            field.setForeground(COLOR_TEXT_P);
            field.setCaretColor(COLOR_TEXT_P);
            field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_BORDER, 1),
                    BorderFactory.createEmptyBorder(5, 8, 5, 8)
            ));
            gbc.gridx = 1;
            gbc.gridwidth = 1;
            gbc.weightx = 0.7;
            panel.add(field, gbc);
        }

        private void initStudentMarksPanel(JPanel panel) {
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(6, 4, 6, 4);

            JLabel title = new JLabel("STUDENT MARKS MANAGER");
            title.setFont(new Font("Segoe UI", Font.BOLD, 15));
            title.setForeground(COLOR_TEXT_P);
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridwidth = 2;
            panel.add(title, gbc);

            JSeparator sep = new JSeparator();
            sep.setForeground(COLOR_BORDER);
            gbc.gridy = 1;
            panel.add(sep, gbc);

            // Student Status Banner
            selectedStudentLabel = new JLabel("⚠️ Please select a student from left table.");
            selectedStudentLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
            selectedStudentLabel.setForeground(COLOR_DANGER);
            gbc.gridy = 2;
            gbc.insets = new Insets(8, 4, 8, 4);
            panel.add(selectedStudentLabel, gbc);

            gbc.gridwidth = 1;
            gbc.insets = new Insets(4, 4, 4, 4);

            // Subject input
            addInputRow(panel, "Subject Name*", marksSubjectField = new JTextField(), gbc, 3);

            // Marks input
            addInputRow(panel, "Marks (0-100)*", marksValueField = new JTextField(), gbc, 4);

            // Action Buttons
            JPanel formButtons = new JPanel(new GridLayout(1, 3, 8, 0));
            formButtons.setOpaque(false);

            addMarkBtn = createButton("Add/Update", COLOR_SUCCESS);
            addMarkBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) { handleAddOrUpdateMark(); }
            });

            removeMarkBtn = createButton("Remove", COLOR_DANGER);
            removeMarkBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) { handleRemoveMark(); }
            });

            JButton clearMarksBtn = createButton("Clear All", COLOR_INPUT_BG);
            clearMarksBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) { handleClearMarks(); }
            });

            formButtons.add(addMarkBtn);
            formButtons.add(removeMarkBtn);
            formButtons.add(clearMarksBtn);

            gbc.gridx = 0;
            gbc.gridy = 5;
            gbc.gridwidth = 2;
            gbc.insets = new Insets(10, 4, 10, 4);
            panel.add(formButtons, gbc);

            // Table Component for entered subject marks
            String[] colNames = {"Subject Title", "Marks (100)", "GP (10.0)", "Grade"};
            marksTableModel = new DefaultTableModel(colNames, 0) {
                @Override
                public boolean isCellEditable(int row, int col) { return false; }
            };

            marksTable = new JTable(marksTableModel);
            marksTable.setBackground(COLOR_CARD);
            marksTable.setForeground(COLOR_TEXT_P);
            marksTable.setSelectionBackground(new Color(59, 130, 246, 100));
            marksTable.setSelectionForeground(COLOR_TEXT_P);
            marksTable.setRowHeight(24);
            marksTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            marksTable.setGridColor(COLOR_INPUT_BG);

            javax.swing.table.JTableHeader h = marksTable.getTableHeader();
            h.setPreferredSize(new Dimension(h.getWidth(), 26));
            h.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value,
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                    label.setBackground(COLOR_INPUT_BG);
                    label.setForeground(COLOR_TEXT_P);
                    label.setFont(new Font("Segoe UI", Font.BOLD, 11));
                    label.setHorizontalAlignment(JLabel.CENTER);
                    label.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 1, COLOR_BORDER));
                    return label;
                }
            });

            javax.swing.table.DefaultTableCellRenderer center = new javax.swing.table.DefaultTableCellRenderer();
            center.setHorizontalAlignment(JLabel.CENTER);
            marksTable.getColumnModel().getColumn(1).setCellRenderer(center);
            marksTable.getColumnModel().getColumn(2).setCellRenderer(center);
            marksTable.getColumnModel().getColumn(3).setCellRenderer(center);

            JScrollPane marksScroll = new JScrollPane(marksTable);
            marksScroll.getViewport().setBackground(COLOR_CARD);
            marksScroll.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));
            marksScroll.setPreferredSize(new Dimension(300, 100));

            gbc.gridy = 6;
            gbc.weighty = 0.5;
            gbc.fill = GridBagConstraints.BOTH;
            panel.add(marksScroll, gbc);

            gbc.weighty = 0.0;
            gbc.fill = GridBagConstraints.HORIZONTAL;

            // Live Result Summary Panel
            JPanel resultCard = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(COLOR_INPUT_BG);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    g2.dispose();
                }
            };
            resultCard.setOpaque(false);
            resultCard.setBorder(new EmptyBorder(8, 12, 8, 12));
            resultCard.setLayout(new GridBagLayout());
            GridBagConstraints rGbc = new GridBagConstraints();
            rGbc.fill = GridBagConstraints.HORIZONTAL;
            rGbc.insets = new Insets(3, 4, 3, 4);

            rGbc.gridy = 0;
            JLabel cardTitle = new JLabel("STUDENT RESULT SUMMARY");
            cardTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
            cardTitle.setForeground(COLOR_TEXT_P);
            rGbc.gridx = 0; rGbc.weightx = 1.0; rGbc.gridwidth = 2;
            resultCard.add(cardTitle, rGbc);

            rGbc.gridwidth = 1;
            
            // Setup Summary Rows
            addSummaryLabelRow(resultCard, "Total Marks:", marksTotalLabel = new JLabel("---"), rGbc, 1);
            addSummaryLabelRow(resultCard, "Average Marks:", marksAverageLabel = new JLabel("---"), rGbc, 2);
            addSummaryLabelRow(resultCard, "Calculated GPA:", marksCgpaLabel = new JLabel("---"), rGbc, 3);
            addSummaryLabelRow(resultCard, "Overall Grade:", marksOverallGradeLabel = new JLabel("---"), rGbc, 4);
            addSummaryLabelRow(resultCard, "Standing:", marksStandingLabel = new JLabel("---"), rGbc, 5);

            gbc.gridy = 7;
            gbc.insets = new Insets(10, 4, 10, 4);
            panel.add(resultCard, gbc);

            // Bottom Buttons Panel
            JPanel bottomButtons = new JPanel(new GridLayout(1, 2, 10, 0));
            bottomButtons.setOpaque(false);

            applyMarksCgpaBtn = createButton("Apply & Sync CGPA", COLOR_SUCCESS);
            applyMarksCgpaBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            applyMarksCgpaBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) { handleApplyMarksCgpa(); }
            });

            JButton backBtn = createButton("Back to Details", COLOR_PRIMARY);
            backBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            backBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) { rightCardLayout.show(rightPanel, "EDITOR"); }
            });

            bottomButtons.add(applyMarksCgpaBtn);
            bottomButtons.add(backBtn);

            gbc.gridy = 8;
            gbc.weighty = 0.2;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.anchor = GridBagConstraints.SOUTH;
            gbc.insets = new Insets(5, 4, 5, 4);
            panel.add(bottomButtons, gbc);
        }

        private void addSummaryLabelRow(JPanel panel, String labelText, JLabel valLabel, GridBagConstraints gbc, int gridy) {
            gbc.gridy = gridy;
            
            JLabel lbl = new JLabel(labelText);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
            lbl.setForeground(COLOR_TEXT_S);
            gbc.gridx = 0; gbc.weightx = 0.5;
            panel.add(lbl, gbc);

            valLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
            valLabel.setForeground(COLOR_TEXT_P);
            gbc.gridx = 1; gbc.weightx = 0.5;
            panel.add(valLabel, gbc);
        }

        private void updateMarksPanel() {
            int row = studentTable.getSelectedRow();
            if (row == -1) {
                selectedStudentLabel.setText("⚠️ Please select a student from left table.");
                selectedStudentLabel.setForeground(COLOR_DANGER);
                marksSubjectField.setEnabled(false);
                marksValueField.setEnabled(false);
                addMarkBtn.setEnabled(false);
                removeMarkBtn.setEnabled(false);
                applyMarksCgpaBtn.setEnabled(false);
                marksTableModel.setRowCount(0);
                
                marksTotalLabel.setText("---");
                marksAverageLabel.setText("---");
                marksCgpaLabel.setText("---");
                marksOverallGradeLabel.setText("---");
                marksStandingLabel.setText("---");
                return;
            }

            // A student is selected!
            String sId = (String) studentTable.getValueAt(row, 0);
            String name = (String) studentTable.getValueAt(row, 1);
            selectedStudentLabel.setText("Managing Marks for: " + name + " (" + sId + ")");
            selectedStudentLabel.setForeground(COLOR_SUCCESS);
            
            marksSubjectField.setEnabled(true);
            marksValueField.setEnabled(true);
            addMarkBtn.setEnabled(true);
            removeMarkBtn.setEnabled(true);
            applyMarksCgpaBtn.setEnabled(true);

            // Load marks from Studentmarks.java
            java.util.HashMap<String, Double> marksMap = Studentmarks.getMarksForStudent(sId);
            marksTableModel.setRowCount(0);
            
            for (java.util.Map.Entry<String, Double> entry : marksMap.entrySet()) {
                String sub = entry.getKey();
                double m = entry.getValue();
                double gp = GradeCalculator.getGradePoint(m);
                String letter = GradeCalculator.getLetterGrade(m);
                marksTableModel.addRow(new Object[]{sub, String.format("%.1f", m), String.format("%.1f", gp), letter});
            }

            calculateLiveMarksSummary(marksMap);
        }

        private void calculateLiveMarksSummary(java.util.HashMap<String, Double> grades) {
            if (grades == null || grades.isEmpty()) {
                marksTotalLabel.setText("0.0");
                marksAverageLabel.setText("0.0%");
                marksCgpaLabel.setText("0.00");
                marksOverallGradeLabel.setText("---");
                marksStandingLabel.setText("---");
                return;
            }

            double total = 0;
            for (double m : grades.values()) {
                total += m;
            }
            double avg = GradeCalculator.calculateAverageMarks(grades);
            double gpa = GradeCalculator.calculateGPA(grades);
            String letter = GradeCalculator.getLetterGrade(avg);
            String standing = GradeCalculator.getGPAClassification(gpa);

            marksTotalLabel.setText(String.format("%.1f / %.1f", total, grades.size() * 100.0));
            marksAverageLabel.setText(String.format("%.2f%%", avg));
            marksCgpaLabel.setText(String.format("%.2f / 10.0", gpa));
            marksOverallGradeLabel.setText(letter + (avg >= 40.0 ? " (PASSED ✅)" : " (FAILED ❌)"));
            marksStandingLabel.setText(standing);
        }

        private void handleAddOrUpdateMark() {
            int row = studentTable.getSelectedRow();
            if (row == -1) return;
            String sId = (String) studentTable.getValueAt(row, 0);

            String subject = marksSubjectField.getText().trim();
            String marksStr = marksValueField.getText().trim();

            if (subject.isEmpty() || marksStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both Subject Name and Marks.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double marks;
            try {
                marks = Double.parseDouble(marksStr);
                if (marks < 0 || marks > 100) {
                    JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100.", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Marks must be a valid decimal number.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Save to Studentmarks
            Studentmarks.addOrUpdateMark(sId, subject, marks);
            
            // Clear inputs
            marksSubjectField.setText("");
            marksValueField.setText("");

            // Reload panel
            updateMarksPanel();
        }

        private void handleRemoveMark() {
            int row = studentTable.getSelectedRow();
            if (row == -1) return;
            String sId = (String) studentTable.getValueAt(row, 0);

            int selectedRow = marksTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a subject row from the marks table to remove.", "Selection Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String subject = (String) marksTable.getValueAt(selectedRow, 0);
            Studentmarks.removeMark(sId, subject);
            updateMarksPanel();
        }

        private void handleClearMarks() {
            int row = studentTable.getSelectedRow();
            if (row == -1) return;
            String sId = (String) studentTable.getValueAt(row, 0);

            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to clear all subject marks for this student?", 
                "Confirm Clear", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                Studentmarks.clearStudentMarks(sId);
                updateMarksPanel();
            }
        }

        private void handleApplyMarksCgpa() {
            int row = studentTable.getSelectedRow();
            if (row == -1) return;
            String sId = (String) studentTable.getValueAt(row, 0);

            java.util.HashMap<String, Double> grades = Studentmarks.getMarksForStudent(sId);
            if (grades == null || grades.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No marks entered to calculate CGPA.", "Sync Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double gpa = GradeCalculator.calculateGPA(grades);
            
            // Find student and update CGPA
            for (Student s : studentManager.getAllStudents()) {
                if (s.getStudentId().equalsIgnoreCase(sId)) {
                    s.setCgpa(gpa);
                    break;
                }
            }

            JOptionPane.showMessageDialog(this, "Successfully calculated and applied CGPA: " + String.format("%.2f", gpa), "CGPA Synced", JOptionPane.INFORMATION_MESSAGE);
            
            // Go back to details view and refresh table
            rightCardLayout.show(rightPanel, "EDITOR");
            refreshData();
        }

        private JButton createButton(String text, Color baseColor) {
            JButton btn = new JButton(text) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    if (getModel().isPressed()) {
                        g2.setColor(baseColor.darker());
                    } else if (getModel().isRollover()) {
                        g2.setColor(baseColor.brighter());
                    } else {
                        g2.setColor(baseColor);
                    }
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setContentAreaFilled(false);
            btn.setBorderPainted(false);
            btn.setPreferredSize(new Dimension(100, 36));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            return btn;
        }

        // --- DASHBOARD CORE EVENTS ---

        /**
         * Re-fetches records from StudentManager and displays them. Updates metrics cards.
         */
        public void refreshData() {
            tableModel.setRowCount(0);

            // Fetch filtered results from search bar
            ArrayList<Student> searchList = studentManager.searchStudent(searchField != null ? searchField.getText() : "");
            
            // Further filter by selected department
            String selectedDept = deptComboBox != null ? (String) deptComboBox.getSelectedItem() : "All Departments";
            if (selectedDept == null) {
                selectedDept = "All Departments";
            }

            // Further filter by selected year
            String selectedYear = yearComboBox != null ? (String) yearComboBox.getSelectedItem() : "All Years";
            if (selectedYear == null) {
                selectedYear = "All Years";
            }

            for (Student s : searchList) {
                // Check department match
                boolean deptMatches = selectedDept.equals("All Departments") || 
                    (s.getCourse() != null && s.getCourse().equalsIgnoreCase(selectedDept));

                // Check year match
                boolean yearMatches = selectedYear.equals("All Years") || 
                    String.valueOf(s.getYear()).equals(selectedYear);

                if (deptMatches && yearMatches) {
                    tableModel.addRow(new Object[]{
                            s.getStudentId(),
                            s.getName(),
                            s.getAge(),
                            s.getCourse(),
                            s.getYear(),
                            String.format("%.1f%%", s.getAttendance()),
                            String.format("%.2f", s.getCgpa())
                    });
                }
            }

            // Sync aggregate KPI values
            ArrayList<Student> all = studentManager.getAllStudents();
            int total = all.size();
            totalStudentsVal.setText(String.valueOf(total));

            if (total > 0) {
                double totalAtt = 0;
                for (Student s : all) {
                    totalAtt += s.getAttendance();
                }
                DecimalFormat df = new DecimalFormat("0.0");
                avgAttendanceVal.setText(df.format(totalAtt / total) + "%");
            } else {
                avgAttendanceVal.setText("0.0%");
            }
        }

        private void filterTable() {
            refreshData();
        }

        private void updateDepartmentComboBox() {
            if (deptComboBox == null) return;
            isUpdatingDeptComboBox = true;

            String selected = (String) deptComboBox.getSelectedItem();
            if (selected == null) {
                selected = "All Departments";
            }

            deptComboBox.removeAllItems();
            deptComboBox.addItem("All Departments");

            ArrayList<String> depts = new ArrayList<>();
            for (Student s : studentManager.getAllStudents()) {
                String d = s.getCourse();
                if (d != null && !d.trim().isEmpty()) {
                    String cleanD = d.trim();
                    boolean exists = false;
                    for (String existing : depts) {
                        if (existing.equalsIgnoreCase(cleanD)) {
                            exists = true;
                            break;
                        }
                    }
                    if (!exists) {
                        depts.add(cleanD);
                    }
                }
            }

            depts.sort(String.CASE_INSENSITIVE_ORDER);

            for (String d : depts) {
                deptComboBox.addItem(d);
            }

            boolean restored = false;
            for (int i = 0; i < deptComboBox.getItemCount(); i++) {
                if (deptComboBox.getItemAt(i).equalsIgnoreCase(selected)) {
                    deptComboBox.setSelectedIndex(i);
                    restored = true;
                    break;
                }
            }

            if (!restored) {
                deptComboBox.setSelectedIndex(0);
            }

            isUpdatingDeptComboBox = false;
        }

        private void loadSelectedRow() {
            int row = studentTable.getSelectedRow();
            if (row == -1) {
                if (studentMarksPanel != null) {
                    updateMarksPanel();
                }
                return;
            }

            String sId = (String) studentTable.getValueAt(row, 0);
            ArrayList<Student> all = studentManager.getAllStudents();

            for (Student s : all) {
                if (s.getStudentId().equals(sId)) {
                    idField.setText(s.getStudentId());
                    idField.setEditable(false); // Locking primary key
                    nameField.setText(s.getName());
                    ageField.setText(String.valueOf(s.getAge()));
                    courseField.setText(s.getCourse());
                    yearField.setText(String.valueOf(s.getYear()));
                    
                    if (studentMarksPanel != null) {
                        updateMarksPanel();
                    }
                    return;
                }
            }
        }

        private void clearForm() {
            studentTable.clearSelection();
            idField.setText("");
            idField.setEditable(true); // Re-allow ID writing
            nameField.setText("");
            ageField.setText("");
            courseField.setText("");
            yearField.setText("");
            
            if (studentMarksPanel != null) {
                updateMarksPanel();
            }
        }

        private void handleAdd() {
            Student s = validateFields();
            if (s == null) return; // Validation failed

            boolean added = studentManager.addStudent(s);
            if (added) {
                JOptionPane.showMessageDialog(this, "Student record successfully added!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                updateDepartmentComboBox();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "A student with this ID already exists.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void handleUpdate() {
            if (idField.isEditable()) {
                JOptionPane.showMessageDialog(this, "Select a student from the left table to edit first.", "Update Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Student s = validateFields();
            if (s == null) return; // Validation failed

            boolean updated = studentManager.updateStudent(idField.getText().trim(), s);
            if (updated) {
                JOptionPane.showMessageDialog(this, "Student record updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                updateDepartmentComboBox();
                refreshData();
            } else {
                JOptionPane.showMessageDialog(this, "Record not found.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        private void handleDelete() {
            String sId = idField.getText().trim();
            if (sId.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Select a student to delete from the list first.", "Delete Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, 
                    "Are you sure you want to permanently delete student " + nameField.getText() + " (" + sId + ")?", 
                    "Confirm Deletion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean deleted = studentManager.deleteStudent(sId);
                if (deleted) {
                    JOptionPane.showMessageDialog(this, "Student record deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                    clearForm();
                    updateDepartmentComboBox();
                    refreshData();
                } else {
                    JOptionPane.showMessageDialog(this, "Record not found.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }

        private Student validateFields() {
            String sId = idField.getText().trim();
            String name = nameField.getText().trim();
            String ageStr = ageField.getText().trim();
            String course = courseField.getText().trim();
            String yearStr = yearField.getText().trim();

            if (sId.isEmpty() || name.isEmpty() || ageStr.isEmpty() || course.isEmpty() || yearStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All input fields marked with (*) must be completed.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return null;
            }

            int age;
            try {
                age = Integer.parseInt(ageStr);
                if (age <= 0 || age > 120) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid age.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return null;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Age must be a valid whole number.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return null;
            }

            int year;
            try {
                year = Integer.parseInt(yearStr);
                if (year < 1 || year > 4) {
                    JOptionPane.showMessageDialog(this, "Year must be a whole number between 1 and 4.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return null;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Year must be a valid whole number.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return null;
            }

            double att = 100.0;
            double cgpa = 0.0;
            if (!idField.isEditable()) { // This is an update!
                for (Student s : studentManager.getAllStudents()) {
                    if (s.getStudentId().equalsIgnoreCase(sId)) {
                        att = s.getAttendance();
                        cgpa = s.getCgpa(); // Preserve existing CGPA!
                        break;
                    }
                }
            }

            return new Student(sId, name, age, course, year, att, cgpa);
        }

        private void showAttendanceDialog() {
            Window parentWindow = SwingUtilities.getWindowAncestor(this);
            AttendanceDialog dialog = new AttendanceDialog((JFrame) parentWindow);
            dialog.setVisible(true);
        }

        private void showArrayListInsightsDialog() {
            Window parentWindow = SwingUtilities.getWindowAncestor(this);
            JDialog dialog = new JDialog((JFrame) parentWindow, "ArrayList vs Array - College Viva Study Guide", true);
            dialog.setSize(680, 520);
            dialog.setLocationRelativeTo(parentWindow);
            dialog.setResizable(true);

            // Slate Visual Design theme matching main DashboardPanel
            Color COLOR_BG = new Color(15, 23, 42);
            Color COLOR_CARD = new Color(30, 41, 59);
            Color COLOR_PRIMARY = new Color(37, 99, 235);
            Color COLOR_TEXT_P = new Color(241, 245, 249);
            Color COLOR_TEXT_S = new Color(148, 163, 184);
            Color COLOR_INPUT_BG = new Color(51, 65, 85);
            Color COLOR_BORDER = new Color(71, 85, 105);

            JPanel contentPanel = new JPanel(new BorderLayout(15, 15));
            contentPanel.setBackground(COLOR_BG);
            contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // Header Title
            JLabel headerLabel = new JLabel("DATA STRUCTURE COMPARISON & ANALYSIS");
            headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
            headerLabel.setForeground(COLOR_TEXT_P);
            headerLabel.setHorizontalAlignment(JLabel.CENTER);
            contentPanel.add(headerLabel, BorderLayout.NORTH);

            // Center Content: Beautifully Formatted Text Area
            JTextArea txtArea = new JTextArea();
            txtArea.setEditable(false);
            txtArea.setBackground(COLOR_CARD);
            txtArea.setForeground(COLOR_TEXT_P);
            txtArea.setCaretColor(COLOR_TEXT_P);
            txtArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            txtArea.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COLOR_BORDER, 1),
                    BorderFactory.createEmptyBorder(12, 15, 12, 15)
            ));

            // Populate the text from Arralist core class
            StringBuilder sb = new StringBuilder();
            sb.append(core.Arralist.getArrayVsArrayListDiff()).append("\n\n");
            sb.append(core.Arralist.getWhyArrayListChosen()).append("\n\n");
            sb.append(core.Arralist.getDataStructuresUsed());
            txtArea.setText(sb.toString());

            JScrollPane scrollPane = new JScrollPane(txtArea);
            scrollPane.getViewport().setBackground(COLOR_CARD);
            scrollPane.setBorder(null);
            contentPanel.add(scrollPane, BorderLayout.CENTER);

            // Close Button
            JButton closeBtn = createButton("Dismiss Analysis", COLOR_PRIMARY);
            closeBtn.setPreferredSize(new Dimension(160, 36));
            closeBtn.addActionListener(e -> dialog.dispose());

            JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            bottomPanel.setOpaque(false);
            bottomPanel.add(closeBtn);
            contentPanel.add(bottomPanel, BorderLayout.SOUTH);

            dialog.add(contentPanel);
            dialog.setVisible(true);
        }


        /**
         * Pop-up Dialog Box (JDialog) for Attendance.
         */
        private class AttendanceDialog extends JDialog {
            private JComboBox<String> dialogDeptCombo;
            private JComboBox<String> dialogYearCombo;
            private JTextField dateField;
            private JTable attendanceTable;
            private DefaultTableModel dialogTableModel;
            private JButton submitBtn;

            public AttendanceDialog(JFrame parent) {
                super(parent, "Mark Daily Attendance - JIS College of Engineering", true);
                setSize(650, 500);
                setLocationRelativeTo(parent);
                setResizable(false);
                
                // Slate Visual Design theme matching main DashboardPanel
                Color COLOR_BG = new Color(15, 23, 42);
                Color COLOR_CARD = new Color(30, 41, 59);
                Color COLOR_PRIMARY = new Color(37, 99, 235);
                Color COLOR_TEXT_P = new Color(241, 245, 249);
                Color COLOR_TEXT_S = new Color(148, 163, 184);
                Color COLOR_INPUT_BG = new Color(51, 65, 85);
                Color COLOR_BORDER = new Color(71, 85, 105);

                JPanel contentPanel = new JPanel(new BorderLayout(15, 15));
                contentPanel.setBackground(COLOR_BG);
                contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

                // --- TOP PANEL: Date & Filters ---
                JPanel topPanel = new JPanel(new GridBagLayout());
                topPanel.setOpaque(false);
                GridBagConstraints gbc = new GridBagConstraints();
                gbc.fill = GridBagConstraints.HORIZONTAL;
                gbc.insets = new Insets(6, 6, 6, 6);

                // 1. Date Field
                JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
                dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
                dateLabel.setForeground(COLOR_TEXT_S);
                gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
                topPanel.add(dateLabel, gbc);

                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
                dateField = new JTextField(sdf.format(new java.util.Date()));
                styleDialogInput(dateField);
                gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.7;
                topPanel.add(dateField, gbc);

                // 2. Department Dropdown
                JLabel deptLabel = new JLabel("Department:");
                deptLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
                deptLabel.setForeground(COLOR_TEXT_S);
                gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
                topPanel.add(deptLabel, gbc);

                dialogDeptCombo = new JComboBox<>();
                styleDialogComboBox(dialogDeptCombo);
                dialogDeptCombo.addItem("All Departments");
                
                ArrayList<String> depts = new ArrayList<>();
                for (Student s : studentManager.getAllStudents()) {
                    String d = s.getCourse();
                    if (d != null && !d.trim().isEmpty()) {
                        String cleanD = d.trim();
                        boolean exists = false;
                        for (String existing : depts) {
                            if (existing.equalsIgnoreCase(cleanD)) {
                                exists = true;
                                break;
                            }
                        }
                        if (!exists) {
                            depts.add(cleanD);
                        }
                    }
                }
                depts.sort(String.CASE_INSENSITIVE_ORDER);
                for (String d : depts) {
                    dialogDeptCombo.addItem(d);
                }
                gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.7;
                topPanel.add(dialogDeptCombo, gbc);

                // 3. Year Dropdown
                JLabel yearLabel = new JLabel("Year:");
                yearLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
                yearLabel.setForeground(COLOR_TEXT_S);
                gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
                topPanel.add(yearLabel, gbc);

                dialogYearCombo = new JComboBox<>();
                styleDialogComboBox(dialogYearCombo);
                dialogYearCombo.addItem("All Years");
                dialogYearCombo.addItem("1");
                dialogYearCombo.addItem("2");
                dialogYearCombo.addItem("3");
                dialogYearCombo.addItem("4");
                gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.7;
                topPanel.add(dialogYearCombo, gbc);

                contentPanel.add(topPanel, BorderLayout.NORTH);

                // --- CENTER PANEL: JTable ---
                String[] columns = {"Student ID", "Student Name", "Mark Present"};
                
                dialogTableModel = new DefaultTableModel(columns, 0) {
                    @Override
                    public Class<?> getColumnClass(int columnIndex) {
                        if (columnIndex == 2) {
                            return Boolean.class; // Natively renders interactive checkboxes
                        }
                        return String.class;
                    }
                    @Override
                    public boolean isCellEditable(int rowIndex, int columnIndex) {
                        return columnIndex == 2;
                    }
                };

                attendanceTable = new JTable(dialogTableModel);
                attendanceTable.setBackground(COLOR_CARD);
                attendanceTable.setForeground(COLOR_TEXT_P);
                attendanceTable.setSelectionBackground(new Color(59, 130, 246, 100));
                attendanceTable.setSelectionForeground(COLOR_TEXT_P);
                attendanceTable.setRowHeight(30);
                attendanceTable.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                attendanceTable.setGridColor(COLOR_INPUT_BG);
                attendanceTable.setFillsViewportHeight(true);

                javax.swing.table.JTableHeader th = attendanceTable.getTableHeader();
                th.setPreferredSize(new Dimension(th.getWidth(), 32));
                th.setDefaultRenderer(new javax.swing.table.DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(JTable table, Object value,
                            boolean isSelected, boolean hasFocus, int row, int column) {
                        JLabel label = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                        label.setBackground(COLOR_INPUT_BG);
                        label.setForeground(COLOR_TEXT_P);
                        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
                        label.setHorizontalAlignment(JLabel.CENTER);
                        label.setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createMatteBorder(0, 0, 2, 1, COLOR_BORDER),
                            BorderFactory.createEmptyBorder(5, 5, 5, 5)
                        ));
                        return label;
                    }
                });

                javax.swing.table.DefaultTableCellRenderer centerRenderer = new javax.swing.table.DefaultTableCellRenderer();
                centerRenderer.setHorizontalAlignment(JLabel.CENTER);
                attendanceTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);

                JScrollPane scrollPane = new JScrollPane(attendanceTable);
                scrollPane.getViewport().setBackground(COLOR_CARD);
                scrollPane.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));
                contentPanel.add(scrollPane, BorderLayout.CENTER);

                // --- BOTTOM PANEL: Action Button ---
                JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
                bottomPanel.setOpaque(false);

                submitBtn = new JButton("Submit Attendance") {
                    @Override
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                        if (getModel().isPressed()) {
                            g2.setColor(COLOR_PRIMARY.darker());
                        } else if (getModel().isRollover()) {
                            g2.setColor(COLOR_PRIMARY.brighter());
                        } else {
                            g2.setColor(COLOR_PRIMARY);
                        }
                        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                        g2.dispose();
                        super.paintComponent(g);
                    }
                };
                submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
                submitBtn.setForeground(Color.WHITE);
                submitBtn.setFocusPainted(false);
                submitBtn.setContentAreaFilled(false);
                submitBtn.setBorderPainted(false);
                submitBtn.setPreferredSize(new Dimension(200, 40));
                submitBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

                bottomPanel.add(submitBtn);
                contentPanel.add(bottomPanel, BorderLayout.SOUTH);

                add(contentPanel);

                // Action Listeners
                ActionListener filterListener = new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        loadFilteredStudents();
                    }
                };
                dialogDeptCombo.addActionListener(filterListener);
                dialogYearCombo.addActionListener(filterListener);

                submitBtn.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        handleSubmit();
                    }
                });

                loadFilteredStudents();
            }

            private void styleDialogInput(JTextField field) {
                Color COLOR_INPUT_BG = new Color(51, 65, 85);
                Color COLOR_TEXT_P = new Color(241, 245, 249);
                Color COLOR_BORDER = new Color(71, 85, 105);
                field.setBackground(COLOR_INPUT_BG);
                field.setForeground(COLOR_TEXT_P);
                field.setCaretColor(COLOR_TEXT_P);
                field.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(COLOR_BORDER, 1),
                        BorderFactory.createEmptyBorder(5, 8, 5, 8)
                ));
            }

            private void styleDialogComboBox(JComboBox<String> comboBox) {
                Color COLOR_INPUT_BG = new Color(51, 65, 85);
                Color COLOR_TEXT_P = new Color(241, 245, 249);
                Color COLOR_BORDER = new Color(71, 85, 105);
                Color COLOR_PRIMARY = new Color(37, 99, 235);

                comboBox.setBackground(COLOR_INPUT_BG);
                comboBox.setForeground(COLOR_TEXT_P);
                comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                comboBox.setBorder(BorderFactory.createLineBorder(COLOR_BORDER, 1));
                
                // Force BasicComboBoxUI to allow full custom coloring bypass of native OS
                comboBox.setUI(new javax.swing.plaf.basic.BasicComboBoxUI() {
                    @Override
                    protected JButton createArrowButton() {
                        JButton btn = new JButton() {
                            @Override
                            public void paint(Graphics g) {
                                Graphics2D g2 = (Graphics2D) g.create();
                                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                                g2.setColor(COLOR_INPUT_BG);
                                g2.fillRect(0, 0, getWidth(), getHeight());
                                g2.setColor(COLOR_TEXT_P);
                                // Draw simple triangle arrow down
                                int[] xPoints = {getWidth() / 2 - 5, getWidth() / 2 + 5, getWidth() / 2};
                                int[] yPoints = {getHeight() / 2 - 3, getHeight() / 2 - 3, getHeight() / 2 + 3};
                                g2.fillPolygon(xPoints, yPoints, 3);
                                g2.dispose();
                            }
                        };
                        btn.setBorder(BorderFactory.createEmptyBorder());
                        btn.setContentAreaFilled(false);
                        btn.setPreferredSize(new Dimension(20, 20));
                        return btn;
                    }
                });

                // Style the dropdown list renderer for dark mode
                comboBox.setRenderer(new javax.swing.plaf.basic.BasicComboBoxRenderer() {
                    @Override
                    public Component getListCellRendererComponent(JList list, Object value,
                            int index, boolean isSelected, boolean cellHasFocus) {
                        JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                        if (isSelected) {
                            label.setBackground(COLOR_PRIMARY);
                            label.setForeground(Color.WHITE);
                        } else {
                            label.setBackground(COLOR_INPUT_BG);
                            label.setForeground(COLOR_TEXT_P);
                        }
                        label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                        return label;
                    }
                });
            }

            private void loadFilteredStudents() {
                dialogTableModel.setRowCount(0);
                String selectedDept = (String) dialogDeptCombo.getSelectedItem();
                String selectedYear = (String) dialogYearCombo.getSelectedItem();

                for (Student s : studentManager.getAllStudents()) {
                    boolean deptMatches = selectedDept.equals("All Departments") || 
                        (s.getCourse() != null && s.getCourse().equalsIgnoreCase(selectedDept));

                    boolean yearMatches = selectedYear.equals("All Years") || 
                        String.valueOf(s.getYear()).equals(selectedYear);

                    if (deptMatches && yearMatches) {
                        dialogTableModel.addRow(new Object[]{
                            s.getStudentId(),
                            s.getName(),
                            Boolean.TRUE // Defaults to Present
                        });
                    }
                }
            }

            private void handleSubmit() {
                String date = dateField.getText().trim();
                if (date.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please enter a valid date.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int rowCount = dialogTableModel.getRowCount();
                if (rowCount == 0) {
                    JOptionPane.showMessageDialog(this, "No students to record attendance for.", "Info", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    return;
                }

                java.util.List<AttendanceRecord> records = new java.util.ArrayList<>();
                int presentCount = 0;
                int absentCount = 0;

                for (int i = 0; i < rowCount; i++) {
                    String sId = (String) dialogTableModel.getValueAt(i, 0);
                    String sName = (String) dialogTableModel.getValueAt(i, 1);
                    Boolean isPresent = (Boolean) dialogTableModel.getValueAt(i, 2);

                    if (isPresent == null) isPresent = Boolean.FALSE;

                    if (isPresent) {
                        presentCount++;
                    } else {
                        absentCount++;
                    }

                    records.add(new AttendanceRecord(sId, sName, date, isPresent));

                    // Mock overall attendance update
                    for (Student s : studentManager.getAllStudents()) {
                        if (s.getStudentId().equalsIgnoreCase(sId)) {
                            double currentAtt = s.getAttendance();
                            if (isPresent) {
                                s.setAttendance(Math.min(100.0, currentAtt + 0.5));
                            } else {
                                s.setAttendance(Math.max(0.0, currentAtt - 1.5));
                            }
                            break;
                        }
                    }
                }

                // Log details to console as guided for DB saving
                System.out.println("====== SUBMITTING ATTENDANCE: " + date + " ======");
                for (AttendanceRecord r : records) {
                    System.out.println(r);
                }
                System.out.println("================================================");

                String msg = String.format(
                    "Attendance Submitted Successfully!\nDate: %s\nTotal Students: %d\nPresent: %d\nAbsent: %d", 
                    date, rowCount, presentCount, absentCount
                );
                JOptionPane.showMessageDialog(this, msg, "Attendance Logged", JOptionPane.INFORMATION_MESSAGE);

                refreshData();
                dispose();
            }
        }

        /**
         * Simple capture architecture class to serialize/save states
         */
        public static class AttendanceRecord {
            private final String studentId;
            private final String name;
            private final String date;
            private final boolean present;

            public AttendanceRecord(String studentId, String name, String date, boolean present) {
                this.studentId = studentId;
                this.name = name;
                this.date = date;
                this.present = present;
            }

            @Override
            public String toString() {
                return String.format("Date: %s | ID: %s | Name: %-15s | Status: %s", 
                    date, studentId, name, present ? "PRESENT" : "ABSENT");
            }
        }
    }

    /**
     * Custom panel to render a scaled circular logo.
     */
    private static class CircularLogoPanel extends JPanel {
        private Image image;

        public CircularLogoPanel(String path, int size) {
            setPreferredSize(new Dimension(size, size));
            setMaximumSize(new Dimension(size, size));
            setMinimumSize(new Dimension(size, size));
            setOpaque(false);
            try {
                ImageIcon icon = new ImageIcon(path);
                image = icon.getImage();
            } catch (Exception e) {
                System.err.println("Could not load logo: " + e.getMessage());
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (image == null) return;

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            
            int w = getWidth();
            int h = getHeight();
            
            // Circular clipping area
            g2.setClip(new java.awt.geom.Ellipse2D.Double(0, 0, w, h));
            
            // Draw image scaled to fit the panel bounds
            g2.drawImage(image, 0, 0, w, h, this);
            g2.dispose();
        }
    }
}
