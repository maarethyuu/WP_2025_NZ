import javax.swing.*;
import java.awt.*;

public class App extends JFrame {
    private JMyPanel panel = new JMyPanel();

    private MazeFacade facade = new MazeFacade();

    public App() {
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Labirynt");
        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);

        JPanel panelMenu = new JPanel(new GridLayout(1, 3));

        JButton buttonDraw = new JButton("Draw");
        JButton buttonBomb = new JButton("Bombs");
        JButton buttonExplode = new JButton("Explode");

        buttonDraw.addActionListener(e -> {
            panel.clearImage();
            facade.createMaze();
            facade.draw(panel.getImage());
            panel.repaint();
        });

        buttonBomb.addActionListener(e -> {
            panel.clearImage();
            facade.addBombs();
            facade.draw(panel.getImage());
            panel.repaint();
        });

        buttonExplode.addActionListener(e -> {
            panel.clearImage();
            facade.detonateBombs();
            facade.draw(panel.getImage());
            panel.repaint();
        });

        panelMenu.add(buttonDraw);
        panelMenu.add(buttonBomb);
        panelMenu.add(buttonExplode);
        add(panelMenu, BorderLayout.NORTH);

        setVisible(true);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(App::new);
    }
}