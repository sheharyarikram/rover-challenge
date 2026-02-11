/*
Rover challenge
Commands: Forward, Backward, Turn Left, Turn Right, Quit
Return status update after each command: (Current direction, current location)

Additional details:
- 2D grid (n x n)
- Default starting direction NORTH
- Input for method is a single command.
- Output: current direction

[(1,0) (1,1)]
[(0,0) (1,0)]
*/

/**
 * The Main class provides an entry point for the application and
 * includes methods to execute commands for a Rover object to navigate on a grid.
 * It handles various commands such as moving forward, backward, and checks
 * the legality of movements within the boundaries of the grid.
 */
public class Main {
    public static int GRID_SIZE = 10;

    public static void main(String[] args) {
        Rover rover = new Rover(GRID_SIZE); // defaults to NORTH
        System.out.println("Initial Rover status: " + rover);
        //int[] directionAndLocation = executeRoverCommand(Command.FORWARD, rover);
    }

    public int[] executeRoverCommand(Command command, Rover rover) {
        switch (command) {
            case FORWARD:
                executeForwardCommand(rover);
                break;
            case BACKWARD:
                //TODO: Add method executeBackwardCommand();
                break;
            //Todo: Add methods and cases to hanlde left, right, quit
            case QUIT:
                break;
            default:
                break;
        }

        //TODO: Compute and return current direction and current grid location (can be extraced to another method)
        return new int[]{rover.getDirection().ordinal(), rover.getGrid().getX(), rover.getGrid().getY()};
    }


    public int[] executeForwardCommand(Rover rover) {
        int currentXCoordinate = rover.getGrid().getX();
        int currentYCoordinate = rover.getGrid().getY();
        Direction currentDirection = rover.getDirection();

        //TODO: To determine moves, need to consider currentDirection as well.
        switch (currentDirection) {
            case NORTH:
                if (isMoveLegal(currentXCoordinate, currentYCoordinate+1)) {
                    rover.getGrid().setY(currentYCoordinate+1);
                }
                break;
            case SOUTH:
                if (isMoveLegal(currentXCoordinate, currentYCoordinate-1)) {
                    rover.getGrid().setY(currentYCoordinate - 1);
                }
                break;
            case EAST:
                if (isMoveLegal(currentXCoordinate + 1, currentYCoordinate)) {
                    rover.getGrid().setY(currentXCoordinate + 1);
                }
                break;
            case WEST:
                if (isMoveLegal(currentXCoordinate - 1, currentYCoordinate)) {
                    rover.getGrid().setY(currentXCoordinate - 1);
                }
                break;
            default:
                break;
        }

        return new int[]{rover.getDirection().ordinal(), rover.getGrid().getX(), rover.getGrid().getY()};
    }

    public boolean isMoveLegal(int futureXCoordinate, int futureYCoordinate) {
        if (futureXCoordinate < 0 || futureXCoordinate > GRID_SIZE) {
            return false;
        }
        if (futureYCoordinate < 0 || futureYCoordinate > GRID_SIZE) {
            return false;
        }
        return true;
    }

    //TODO: Add test cases for legality of moves.

}
