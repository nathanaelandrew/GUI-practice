package PasswordValidation;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class PasswordValidation extends JFrame {
    private JPanel contentPanel;
    private JTextField passwordTextField;
    private JLabel statusLabel;
    private String realPas = "";

    public PasswordValidation() {
        setTitle("Password Validation");
        setContentPane(contentPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        passwordTextField.getDocument().addDocumentListener(new DocumentListener() {
            private int lastLength = 0;

            @Override
            public void insertUpdate(DocumentEvent e) {
                handleChange();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                handleChange();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {}

            private void handleChange() {
                SwingUtilities.invokeLater(() -> {
                    String displayed = passwordTextField.getText();

                    if(displayed.length() > lastLength) {
                        char added = displayed.charAt(displayed.length() - 1);
                        realPas += added;
                    } else if (displayed.length() < lastLength && !realPas.isEmpty()) {
                        realPas = realPas.substring(0, realPas.length() - 1);
                    }

                    lastLength = realPas.length();
                    passwordTextField.setText("*".repeat(realPas.length()));
                    validatePassword(realPas);
                });
            }
        });
    }

    private void validatePassword(String password) {
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*(),.?\\\":{}|<>_+=-].*");
        boolean hasMinLength = password.length() >= 8;

        if(password.isEmpty()) {
            statusLabel.setForeground(Color.BLACK);
            statusLabel.setText("Enter password");
        } else if(!hasMinLength) {
            statusLabel.setForeground(Color.RED);
            statusLabel.setText("Password must be 8 characters long");
        } else if(!hasDigit) {
            statusLabel.setForeground(Color.RED);
            statusLabel.setText("Password must contain at least one digit");
        } else if(!hasSpecial) {
            statusLabel.setForeground(Color.RED);
            statusLabel.setText("Password must contain at least one special character");
        } else {
            statusLabel.setForeground(Color.GREEN);
            statusLabel.setText("Password is valid");
        }
    }
}
