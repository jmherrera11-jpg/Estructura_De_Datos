package ejecutable;

import java.util.Scanner;
import javax.swing.SwingUtilities;
import controller.NotationConverter;
import model.StackList;
import view.MainInterface;

public class Main {
    public static void main(String[] args) throws Exception {
        try {
            // Establecer el look and feel del sistema
            javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getLookAndFeel());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainInterface().setVisible(true);
            }
        });
    }
}
