import java.awt.*;
import javax.swing.*;

public class SecondaryDisplay implements DisplayObserver {
    private final JTextField secondaryScreen;

    public SecondaryDisplay() {
        secondaryScreen = new JTextField();
        secondaryScreen.setEditable(false);
        secondaryScreen.setFont(new Font("Arial", Font.BOLD, 24));
        secondaryScreen.setPreferredSize(new Dimension(400, 50));
        secondaryScreen.setBackground(Color.BLACK);
        secondaryScreen.setForeground(Color.WHITE);

        
        JFrame frame = new JFrame("Secondary Display");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(secondaryScreen);
        frame.pack();
        frame.setVisible(true);
    }

    

    @Override
    public void update(String displayText) {
        secondaryScreen.setText("Observed: " + displayText);

        try {
            int number = Integer.parseInt(displayText);
            if (number >= 0) {
                secondaryScreen.setForeground(Color.GREEN);
            } else {
                secondaryScreen.setForeground(Color.RED);
            }
        } catch (NumberFormatException e) {
            secondaryScreen.setForeground(Color.WHITE);
        }
    }
}