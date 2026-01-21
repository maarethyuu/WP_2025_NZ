import javax.swing.*;
import java.awt.*;

public class JMyPanel extends JPanel {
    private Image image;
    public Image getImage() { return image; }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        if (image == null) {
            image = createImage(getWidth(), getHeight());
        }
        g.drawImage(image, 0, 0, this);
    }

    public void clearImage() {
        if(image != null) {
            Graphics g = image.getGraphics();
            g.setColor(getBackground());
            g.fillRect(0,0, getWidth(), getHeight());
        }
    }
}