package CharacterRemover;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CharacterRemover extends JFrame {

    private JCheckBox vowelCheckBox;
    private JCheckBox consonantCheckBox;
    private JCheckBox numberCheckBox;
    private JButton removeButton;
    private JButton restoreButton;
    private JLabel textLabel;
    private JPanel contentPanel;

    private String originalText = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public CharacterRemover() {
        setTitle("Character Remover");
        setContentPane(contentPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();

        textLabel.setText(originalText);

        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeCharacters();
            }
        });

        restoreButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                restoreText();
            }
        });
    }

    private void removeCharacters() {
        String text = originalText;

        if(vowelCheckBox.isSelected()) {
            text = text.replaceAll("[AEIOUaeiou]", "");
        }

        if(consonantCheckBox.isSelected()) {
            text = text.replaceAll("[BCDFGHJKLMNPQRSTVWXYZbcdfghjklmnpqrstvwxyz]", "");
        }

        if(numberCheckBox.isSelected()) {
            text = text.replaceAll("[0-9]", "");
        }

        textLabel.setText(text);
    }

    private void restoreText() {
        textLabel.setText(originalText);
        vowelCheckBox.setSelected(false);
        consonantCheckBox.setSelected(false);
        numberCheckBox.setSelected(false);
    }

    public static class Main {
        public static void main(String[] args) {
            CharacterRemover c = new CharacterRemover();
        }
    }
}
