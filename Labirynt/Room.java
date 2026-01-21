import java.awt.*;

public class Room extends MapSite {
    private int nr;
    private MapSite[] sites = new MapSite[4];

    private boolean hasBomb = false;
    private boolean exploded = false;

    public Room(int x, int y, int nr) {
        super(x, y);
        this.nr = nr;
    }

    public int getNumber() { return nr; }
    public void setHasBomb(boolean hasBomb) { this.hasBomb = hasBomb; }
    public boolean hasBomb() { return hasBomb; }
    public void setExploded(boolean exploded) { this.exploded = exploded; }

    @Override
    public void draw(Image image) {
        for (MapSite mapSite : sites) {
            if (mapSite != null)
                mapSite.draw(image);
        }

        drawBomb(image);
    }

    private void drawBomb(Image image) {
        Graphics g = image.getGraphics();
        int centerX = getX() + Length / 2;
        int centerY = getY() + Length / 2;

        if (exploded) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("*BOOM*", centerX - 35, centerY + 5);
        } else if (hasBomb) {
            g.setColor(Color.BLACK);
            g.fillOval(centerX - 8, centerY - 8, 16, 16);
            g.setColor(Color.RED);
            g.drawString("@", centerX - 4, centerY + 5);
        }
    }

    public void setSite(Directions d, MapSite mapSite) {
        if (mapSite instanceof Wall) {
            switch (d) {
                case North -> {
                    mapSite.setX(getX());
                    mapSite.setY(getY());
                    ((Wall)mapSite).setDirection(Directions.North);
                }
                case West -> {
                    mapSite.setX(getX());
                    mapSite.setY(getY());
                    ((Wall)mapSite).setDirection(Directions.West);
                }
                case South -> {
                    mapSite.setX(getX());
                    mapSite.setY(getY() + Length);
                    ((Wall)mapSite).setDirection(Directions.South);
                }
                case East -> {
                    mapSite.setX(getX() + Length);
                    mapSite.setY(getY());
                    ((Wall)mapSite).setDirection(Directions.East);
                }
            }
        }
        sites[d.ordinal()] = mapSite;
    }
}