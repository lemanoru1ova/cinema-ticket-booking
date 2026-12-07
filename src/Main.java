import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable()
        {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    System.out.println("[Main] LookAndFeel error: " + e.getMessage());
                }

                MainFrame frame = new MainFrame();
                frame.setVisible(true);

                System.out.println("[Main] Program started successfully.");
            }
        });
    }
}