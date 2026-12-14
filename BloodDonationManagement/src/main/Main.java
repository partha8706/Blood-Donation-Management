
package main;

import javax.swing.SwingUtilities;
import ui.LoginGUI;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new LoginGUI();
        });

    }
}
