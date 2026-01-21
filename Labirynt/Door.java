import java.awt.*;

public class Door extends MapSite {
    private Room room_1;
    private Room room_2;
    private Directions direction;

    public Door(Room room_1, Room room_2) {
        super(-1, -1);
        this.room_1 = room_1;
        this.room_2 = room_2;
        int x1 = room_1.getX();
        int y1 = room_1.getY();
        int x2 = room_2.getX();
        int y2 = room_2.getY();

        if (x2 > x1) {
            setX(x2);
            setY(y2);
            room_1.setSite(Directions.East, this);
            room_2.setSite(Directions.West, this);
            direction = Directions.East;
        } else if (x1 > x2) {
            setX(x1);
            setY(y1);
            room_2.setSite(Directions.East, this);
            room_1.setSite(Directions.West, this);
            direction = Directions.East;
        } else {
            direction = Directions.North;
            if (y2 > y1) {
                setX(x2);
                setY(y2);
                room_1.setSite(Directions.South, this);
                room_2.setSite(Directions.North, this);
            } else {
                setX(x1);
                setY(y1);
                room_2.setSite(Directions.South, this);
                room_1.setSite(Directions.North, this);
            }
        }
    }

    @Override
    public void draw(Image image) {
        int x = getX();
        int y = getY();
        Graphics graphics = image.getGraphics();
        graphics.setColor(Color.BLACK);

        if (direction == Directions.East) {
            graphics.drawLine(x, y, x, y + MapSite.Length / 3);
            graphics.drawLine(x, y + 2 * MapSite.Length / 3, x, y + MapSite.Length);
        } else {
            graphics.drawLine(x, y, x + MapSite.Length / 3, y);
            graphics.drawLine(x + 2 * MapSite.Length / 3, y, x + MapSite.Length, y);
        }
    }
}