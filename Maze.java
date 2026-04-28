import java.io.File;
import java.io.FileWriter;

public class Maze {
    //a structure with paths, a start, and an end
    public Space[] spaces;
    // make spaces, grid, and map ids

    public boolean initialize( String filename ) {
// initialize FileWriter for file
        File mazeFile = new File(filename);
        System.out.println(filename);

        boolean result = true;
        FileWriter writer = null;
        System.out.println(filename.replace(',', ' '));
        return result;
    }

    // Space find(spaceID) {
    // }

    public Connections[] connection;
}
