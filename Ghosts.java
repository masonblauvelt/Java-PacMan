import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class Ghosts{
    private int row;
    private int col;
    private int size=25;//size of ghosts

    private Color color;
    private Random random= new Random();

    /**
     * constructor for ghosts
     * @param row
     * @param col
     * @param color
     */
    public Ghosts(int row,int col,Color color){
        this.row=row;
        this.col=col;
        this.color=color;
    }

    /**
     * draws the ghost
     * @param g
     */
    void drawGhost(Graphics g){
        int x = col*size;
        int y = row*size;

        g.setColor(color);
        g.fillOval(x,y,size,size);//dome
        // Ghost bottom
        g.fillRect(x, y + 12, size, 13);

        // Eyes
        g.setColor(Color.WHITE);
        g.fillOval(x + 5, y + 7, 7, 9);
        g.fillOval(x + 14, y + 7, 7, 9);

        // Pupils
        g.setColor(Color.BLUE);
        g.fillOval(x + 7, y + 10, 3, 4);
        g.fillOval(x + 16, y + 10, 3, 4);
    }
    //getters
    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    /**
     * moves the ghost
     * @param board
     */
    public void move(GameBoard board){
        ArrayList<int[]> moves = new ArrayList<>();//arraylist
        // Check possible directions.
        if (board.isWalkable(row - 1, col)) {//checks up
            moves.add(new int[]{-1, 0});
        }
        if (board.isWalkable(row + 1, col)) { //checks down
            moves.add(new int[]{1, 0});
        }
        if (board.isWalkable(row, col - 1)) { //checks left
            moves.add(new int[]{0, -1});
        }
        if (board.isWalkable(row, col + 1)) { //checks right
            moves.add(new int[]{0, 1});
        }
        if(moves.size()>0){ //if there are available moves
            int choice = random.nextInt(moves.size());//picks a random choice
            int[] direction = moves.get(choice); //sets the direction of the choice
            row+=direction[0]; //direction for row
            col+=direction[1]; //direction for column
        }
    }

    /**
     * resets ghost
     * @param row
     * @param col
     */
    public void reset(int row, int col){
        this.row=row;
        this.col=col;

    }
}
