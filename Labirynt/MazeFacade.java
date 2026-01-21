import java.awt.*;
import java.util.Random;

public class MazeFacade {
    private Maze currentMaze;
    private final MazeBuilder builder;

    public MazeFacade() {
        this.builder = new StandardMazeBuilder();
    }

    public void createMaze() {
        builder.buildMaze();

        int x = 50;
        int y = 50;
        int L = MapSite.Length;


        builder.buildRoom(1, x, y);
        builder.buildRoom(2, x, y + L);
        builder.buildRoom(3, x, y + 2 * L);
        builder.buildRoom(4, x + L, y + L);
        builder.buildRoom(5, x + 2 * L, y);
        builder.buildRoom(6, x + 2 * L, y + L);
        builder.buildRoom(7, x + 2 * L, y + 2 * L);
        builder.buildRoom(8, x + 3 * L, y + L);

        builder.buildDoor(1, 2);
        builder.buildDoor(2, 3);
        builder.buildDoor(2, 4);
        builder.buildDoor(4, 6);
        builder.buildDoor(5, 6);
        builder.buildDoor(6, 7);
        builder.buildDoor(6, 8);

        this.currentMaze = builder.getMaze();
    }

    public void draw(Image image) {
        if (currentMaze != null) {
            currentMaze.draw(image);
        }
    }

    public void addBombs() {
        if (currentMaze == null) return;
        Random rand = new Random();
        for (Room room : currentMaze.getRooms()) {
            room.setHasBomb(rand.nextBoolean());
            room.setExploded(false);
        }
    }

    public void detonateBombs() {
        if (currentMaze == null) return;
        for (Room room : currentMaze.getRooms()) {
            if (room.hasBomb()) {
                room.setExploded(true);
            }
        }
    }
}