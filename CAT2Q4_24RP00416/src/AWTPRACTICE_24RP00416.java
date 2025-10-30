import java.awt.*;
import java.awt.event.*;

public class AWTPRACTICE_24RP00416 extends Frame implements ActionListener {
    TextField inputField;
    Button displayButton, closeButton;
    TextArea outputArea;
    Label titleLabel;

    public AWTPRACTICE_24RP00416() {
        setUndecorated(true); // Remove default title bar
        setSize(700, 400);
        setLayout(null);
        setVisible(true);
        setBackground(Color.LIGHT_GRAY); // Frame background
        setResizable(false);

        titleLabel = new Label("AWT PRACTICE", Label.CENTER);
        titleLabel.setBounds(0, 0, 640, 40);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setBackground(Color.DARK_GRAY);
        titleLabel.setForeground(Color.WHITE);
        add(titleLabel);

        // Custom close button
        closeButton = new Button("X");
        closeButton.setBounds(640, 0, 60, 40);
        closeButton.setFont(new Font("Arial", Font.BOLD, 18));
        closeButton.setBackground(Color.BLACK);
        closeButton.setForeground(Color.WHITE);
        add(closeButton);
        closeButton.addActionListener(e -> dispose());

        // Input field
        inputField = new TextField();
        inputField.setBounds(30, 60, 120, 30);
        inputField.setFont(new Font("Arial", Font.BOLD, 14));
        add(inputField);

        displayButton = new Button("DISPLAY");
        displayButton.setBounds(30, 110, 120, 40);
        displayButton.setFont(new Font("Arial", Font.BOLD, 16));
        displayButton.setBackground(Color.BLACK);
        displayButton.setForeground(Color.WHITE);
        add(displayButton);
        displayButton.addActionListener(this);

        outputArea = new TextArea();
        outputArea.setBounds(180, 60, 480, 280);
        outputArea.setFont(new Font("Monospaced", Font.BOLD, 14));
        outputArea.setEditable(false);
        outputArea.setBackground(new Color(30, 30, 30)); // Dark gray
        outputArea.setForeground(Color.WHITE);
        add(outputArea);
    }

    public void actionPerformed(ActionEvent e) {
        outputArea.setText(""); // Clear previous output
        try {
            int number = Integer.parseInt(inputField.getText().trim());
            for (int i = 1; i <= 10; i++) {
                outputArea.append(number + " * " + i + " = " + (number * i) + "\n");
            }
        } catch (NumberFormatException ex) {
            outputArea.setText("Please enter a valid number.");
        }
    }

    public static void main(String[] args) {
        AWTPRACTICE_24RP00416 frame = new AWTPRACTICE_24RP00416();
        frame.setLocationRelativeTo(null); // Center window
    }
}
