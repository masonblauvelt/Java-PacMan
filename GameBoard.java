import javax.swing.*;
import java.awt.*;

public class GameBoard extends JPanel{
    public static final int WALL = 0; //for walls
    public static final int DOT = 1; //for dots
    public static final int EMPTY = 2; //for empty spaces

    public static final String[] MAZE = { //array for gameboard
            "#####################",
            "#.........#.........#",
            "#.###.###.#.###.###.#",
            "#...#..... .....#...#",
            "###.#.###.###.###.#.#",
            "#...#...#...#...#...#",
            "#.#####.#.#.##.##.#.#",
            "#....... ... .......#",
            "#.#####.#.#.##.##.#.#",
            "#...#...#...#...#...#",
            "###.#.###.###.###.#.#",
            "#...#..... .....#...#",
            "#.###.###.#.###.###.#",
            "#.........#.........#",
            "#####################"
    };


    private int rows;
    private int cols;
    private int[][] board; //2d array for board
    private int tileSize = 25; //size of each tile

    /**
     * constructor for gameboard
     * @param rows
     * @param cols
     */
    public GameBoard(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;

        board = new int[rows][cols]; //creates new board

        setBackground(Color.BLACK); //sets the backgroud color to black

        setPreferredSize(new Dimension(cols * 25, rows * 25)); //sets the preferred size
        //fills the board
        for(int i = 0; i < rows;i++){
            for(int j = 0; j < cols;j++){
                if(MAZE[i].charAt(j)=='#'){
                    board[i][j]=WALL;
                }
                else{
                    board[i][j]=DOT;

                }
            }
        }
        setPreferredSize(new Dimension(cols*tileSize,rows*tileSize));
        setBackground(Color.BLACK);//sets background to black
        setFocusable(true);//sets focusable
    }

    /**
     * resets the board after round
     */
    public void resetBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (MAZE[i].charAt(j) == '#') {
                    board[i][j] = WALL;
                } else {
                    board[i][j] = DOT;

                }
            }
        }
    }

    /**
     * checks if the tile isnt a wall or in bounds
     * @param row
     * @param col
     * @return
     */
    public boolean isWalkable(int row,int col){
        if(row <0 || row >=rows || col <0 || col>=cols){
            return false;
        }
        return board[row][col]!=WALL;
    }

    /**
     * changes the dot to empty in tile
     * @param row
     * @param col
     * @return
     */
    public boolean collectDot(int row, int col){
        if(board[row][col]==DOT){
            board[row][col]=EMPTY;
            return true;
        }
        return false;
    }
//getters
    public int getRows() {
        return rows;
    }

    public int getTileSize() {
        return tileSize;
    }

    public int getCols() {
        return cols;
    }

    public int[][] getBoard() {
        return board;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        //draw grid and collectable dots
        for(int i = 0; i < rows; i++){
            for(int j = 0; j< cols;j++){

                int x = j * tileSize;
                int y = i * tileSize;
                //makes the wall blue and fills
               if(board[i][j]==WALL){
                   g.setColor(Color.BLUE);
                   g.fillRect(x,y,tileSize,tileSize);
               }
               //draws the dots
               else if (board[i][j]==DOT){
               g.setColor(Color.WHITE);
               g.fillOval(x+10,y+10,5,5);
               }
            }
        }
    }
}
