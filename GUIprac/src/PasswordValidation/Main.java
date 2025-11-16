package PasswordValidation;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                PasswordValidation p = new PasswordValidation();
                p.setVisible(true);
            }
        });
    }
}
