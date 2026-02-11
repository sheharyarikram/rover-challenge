public class Rover {


    private Direction direction;
    private Grid grid;
    private int size;

    // Default constructor
    public Rover() {
        this.direction = Direction.NORTH;
        this.grid = new Grid();
    }

    public Rover(int size) {
        this.direction = Direction.NORTH;
        this.grid = new Grid(0, 0, size);
    }

    // Parameterized constructor
    public Rover(Direction direction) {
        this.direction = direction;
    }

    // Getter
    public Direction getDirection() {
        return direction;
    }

    // Setter
    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    // Getter for Grid
    public Grid getGrid() {
        return grid;
    }

    // Setter for Grid
    public void setGrid(Grid grid) {
        this.grid = grid;
    }

    @Override
    public String toString() {
        return "Rover{" +
                "direction=" + direction +
                ", grid=" + grid +
                '}';
    }
}
