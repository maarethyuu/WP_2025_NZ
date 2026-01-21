public class StandardMazeBuilder implements MazeBuilder {
    private Maze currentMaze;

    @Override
    public void buildMaze() {
        currentMaze = new Maze();
    }

    @Override
    public void buildRoom(int roomNr, int x, int y) {
        Room room = new Room(x, y, roomNr);

        room.setSite(Directions.North, new Wall(Directions.North));
        room.setSite(Directions.South, new Wall(Directions.South));
        room.setSite(Directions.East, new Wall(Directions.East));
        room.setSite(Directions.West, new Wall(Directions.West));

        currentMaze.addRoom(room);
    }

    @Override
    public void buildDoor(int roomOneNr, int roomTwoNr) {
        Room r1 = currentMaze.getRoom(roomOneNr);
        Room r2 = currentMaze.getRoom(roomTwoNr);

        if (r1 != null && r2 != null) {
            new Door(r1, r2);
        }
    }

    @Override
    public Maze getMaze() {
        return currentMaze;
    }
}