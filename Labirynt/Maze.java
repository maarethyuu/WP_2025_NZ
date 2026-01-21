import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Maze {
    private List<Room> rooms = new ArrayList<>();

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public Room getRoom(int nr) {
        for (Room r : rooms) {
            if (r.getNumber() == nr) return r;
        }
        return null;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void draw(Image image) {
        for (Room r : rooms) {
            r.draw(image);
        }
    }
}