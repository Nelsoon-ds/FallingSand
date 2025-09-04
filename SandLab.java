import java.awt.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class SandLab
{
    public static void main(String[] args)
    {
        SandLab lab = new SandLab(120, 80);
        //lab.run();
    }

    //add constants for particle types here
    public static final int EMPTY = 0;
    public static final int METAL = 1;
    public static final int SAND = 2;

    //do not add any more fields
    private int[][] grid;
    private SandDisplay display;

    public SandLab(int numRows, int numCols)
    {
        String[] names;
        names = new String[3];
        names[EMPTY] = "Empty";
        names[METAL] = "Metal";
        names[SAND] = "Sand";
        display = new SandDisplay("Falling Sand", numRows, numCols, names);
        grid = new int[numRows][numCols];
    }

    //called when the user clicks on a location using the given tool
    private void locationClicked(int row, int col, int tool)
    {
        // empty
        if (tool == METAL) {
            grid[row][col] = METAL;
        } else if (tool == EMPTY)  {
            grid[row][col] = EMPTY;
        }  else if (tool == SAND) {
            grid[row][col] = SAND;
        }
    }

    //copies each element of grid into the display
    // Opdater display metoden bliver kaldt af "kør" metoden med små intervaller.
    // dens job er at tegne hver partikel (og de tomme rum) som er i grid'en --> ovenpå displayet.
    // Det skal den gøre med sanddisplays set color metode. Færdiggør metoden så tomme lokationer bliver vist i en farve og metal bliver vist i en anden
    public void updateDisplay()
    {
        for (int row = 0; row < grid[row].length; row++ ) {

            for (int col = 0; col < grid[col].length; col++) {
                if (grid[row][col] == EMPTY) {
                    display.setColor(row, col, Color.gray);
                } else if (grid[row][col] == METAL) {
                    display.setColor(row, col, Color.red);
                } else if (grid[row][col] == SAND) {
                    display.setColor(row, col, Color.yellow);
                }
                System.out.println("Row: " + row + "Col: " + col);

            }
        }}

    //called repeatedly.
    //causes one random particle to maybe do something.
    public void step()
    {
        int randomRow = new Random().nextInt(grid.length);
        int randomCol = new Random().nextInt(grid.length);
// Mine sidste tanker var at jeg tilføjede boundary checket i starten og jeg har en antagelse om at randomRow + 1 burde give mig positionen under min nuværende row.
        if (randomRow + 1 < grid.length && randomCol + 1 < grid.length && grid[randomRow][randomCol] == SAND && grid[randomRow + 1][randomCol + 1] == EMPTY) {
            grid[randomRow][randomCol] = grid[randomRow][randomCol + 1];
        }}


    //do not modify
    public void run()
    {
        while (true)
        {
            for (int i = 0; i < display.getSpeed(); i++)
                step();
            updateDisplay();
            display.repaint();
            display.pause(1);  //wait for redrawing and for mouse
            int[] mouseLoc = display.getMouseLocation();
            if (mouseLoc != null)  //test if mouse clicked
                locationClicked(mouseLoc[0], mouseLoc[1], display.getTool());
        }
    }
}
