import java.awt.*;
import java.awt.event.*;
import javax.swing.JOptionPane;

public class AWT_MENU_PRACTICE_24RP00416 extends Frame implements ActionListener, WindowListener {

    Button loginBtn, studentBtn;
    Button menuPagesBtn, menuEditBtn, menuHelpBtn;
    Panel mainPanel, loginPanel, studentPanel;
    CardLayout cardLayout;

    public AWT_MENU_PRACTICE_24RP00416() {
        super("AWT MENUS PRACTICE"); // Title
        setSize(850, 500);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        addWindowListener(this);

        // ===== HEADER =====
        Panel header = new Panel();
        header.setBackground(new Color(50, 100, 180));
        header.setLayout(new FlowLayout(FlowLayout.CENTER));
        Label title = new Label("AWT MENUS PRACTICE", Label.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title);

        // ===== MENU BUTTON BAR =====
        Panel menuBar = new Panel();
        menuBar.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 5));
        menuBar.setBackground(new Color(70, 120, 200));

        menuPagesBtn = new Button("PAGES");
        menuPagesBtn.setBackground(new Color(80, 150, 255));
        menuPagesBtn.setForeground(Color.WHITE);
        menuPagesBtn.setFont(new Font("Arial", Font.BOLD, 13));
        menuBar.add(menuPagesBtn);

        menuEditBtn = new Button("EDIT");
        menuEditBtn.setBackground(new Color(80, 150, 255));
        menuEditBtn.setForeground(Color.WHITE);
        menuEditBtn.setFont(new Font("Arial", Font.BOLD, 13));
        menuBar.add(menuEditBtn);

        menuHelpBtn = new Button("HELP");
        menuHelpBtn.setBackground(new Color(80, 150, 255));
        menuHelpBtn.setForeground(Color.WHITE);
        menuHelpBtn.setFont(new Font("Arial", Font.BOLD, 13));
        menuBar.add(menuHelpBtn);

        // Combine header + menu bar
        Panel northPanel = new Panel(new BorderLayout());
        northPanel.add(header, BorderLayout.NORTH);
        northPanel.add(menuBar, BorderLayout.SOUTH);
        add(northPanel, BorderLayout.NORTH);

        // ===== LEFT SIDEBAR =====
        Panel leftSidebar = new Panel();
        leftSidebar.setLayout(new GridLayout(6, 1, 10, 10));
        leftSidebar.setBackground(new Color(200, 220, 255));

        Label menuLabel = new Label("PAGES MENU", Label.CENTER);
        menuLabel.setFont(new Font("Arial", Font.BOLD, 14));
        menuLabel.setForeground(Color.BLACK);
        leftSidebar.add(menuLabel);

        loginBtn = new Button("LOGIN PAGE");
        loginBtn.setBackground(new Color(80, 150, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 13));
        leftSidebar.add(loginBtn);

        studentBtn = new Button("STUDENT PAGE");
        studentBtn.setBackground(new Color(80, 150, 255));
        studentBtn.setForeground(Color.WHITE);
        studentBtn.setFont(new Font("Arial", Font.BOLD, 13));
        leftSidebar.add(studentBtn);

        // fill space
        for (int i = 0; i < 3; i++) leftSidebar.add(new Label(""));

        add(leftSidebar, BorderLayout.WEST);

        // ===== RIGHT SIDEBAR =====
        Panel rightSidebar = new Panel();
        rightSidebar.setBackground(new Color(230, 230, 230));
        rightSidebar.setLayout(new BorderLayout());
        Label info = new Label("IPRC KARONGI", Label.CENTER);
        info.setFont(new Font("Arial", Font.BOLD, 14));
        info.setForeground(new Color(80, 80, 80));
        rightSidebar.add(info, BorderLayout.NORTH);
        add(rightSidebar, BorderLayout.EAST);

        // ===== MAIN PANEL =====
        cardLayout = new CardLayout();
        mainPanel = new Panel(cardLayout);

        // ---- Login Page ----
        loginPanel = new Panel(null);
        loginPanel.setBackground(new Color(240, 250, 255));

        Label loginTitle = new Label("LOGIN PAGE", Label.CENTER);
        loginTitle.setFont(new Font("Arial", Font.BOLD, 18));
        loginTitle.setBounds(310, 60, 200, 30);
        loginPanel.add(loginTitle);

        Label userLbl = new Label("Username:");
        userLbl.setBounds(270, 130, 80, 25);
        loginPanel.add(userLbl);

        TextField userField = new TextField();
        userField.setBounds(360, 130, 150, 25);
        loginPanel.add(userField);

        Label passLbl = new Label("Password:");
        passLbl.setBounds(270, 170, 80, 25);
        loginPanel.add(passLbl);

        TextField passField = new TextField();
        passField.setEchoChar('*');
        passField.setBounds(360, 170, 150, 25);
        loginPanel.add(passField);

        Button loginAction = new Button("LOGIN");
        loginAction.setBounds(320, 230, 100, 35);
        loginAction.setBackground(new Color(0, 120, 200));
        loginAction.setForeground(Color.WHITE);
        loginPanel.add(loginAction);

        // ---- Student Page ----
        studentPanel = new Panel(null);
        studentPanel.setBackground(new Color(255, 250, 230));

        Label studentTitle = new Label("STUDENT PAGE", Label.CENTER);
        studentTitle.setFont(new Font("Arial", Font.BOLD, 18));
        studentTitle.setBounds(310, 60, 200, 30);
        studentPanel.add(studentTitle);

        Label infoLbl = new Label("Muhamadi Havugimana - 24RP00416", Label.CENTER);
        infoLbl.setFont(new Font("Arial", Font.PLAIN, 15));
        infoLbl.setBounds(250, 180, 300, 30);
        studentPanel.add(infoLbl);

        // Add pages to main panel
        mainPanel.add(loginPanel, "Login");
        mainPanel.add(studentPanel, "Student");
        add(mainPanel, BorderLayout.CENTER);

        // ===== ACTION LISTENERS =====
        loginBtn.addActionListener(this);
        studentBtn.addActionListener(this);
        menuPagesBtn.addActionListener(this);
        menuEditBtn.addActionListener(this);
        menuHelpBtn.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginBtn || e.getSource() == menuPagesBtn) {
            cardLayout.show(mainPanel, "Login");
        } else if (e.getSource() == studentBtn) {
            cardLayout.show(mainPanel, "Student");
        } else if (e.getSource() == menuEditBtn) {
            JOptionPane.showMessageDialog(this, "EDIT menu clicked!");
        } else if (e.getSource() == menuHelpBtn) {
            JOptionPane.showMessageDialog(this, "HELP menu clicked!");
        }
    }

    // Window controls
    @Override public void windowOpened(WindowEvent e) {}
    @Override public void windowClosing(WindowEvent e) { dispose(); System.exit(0); }
    @Override public void windowClosed(WindowEvent e) {}
    @Override public void windowIconified(WindowEvent e) {}
    @Override public void windowDeiconified(WindowEvent e) {}
    @Override public void windowActivated(WindowEvent e) {}
    @Override public void windowDeactivated(WindowEvent e) {}

    public static void main(String[] args) {
        new AWT_MENU_PRACTICE_24RP00416();
    }
}
