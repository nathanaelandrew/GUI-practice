package CharacterRemover;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                CharacterRemover c = new CharacterRemover();
                c.setVisible(true);
            }
        });
    }
}
