import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Random;

public class PlayGame extends GameBoard{
    private PacMan pacMan;
    private Ghosts[] ghosts;
    private int score = 0;
    private boolean gameOver = false;
    private String gameOverMessage="";
    private Timer pacManTimer;
    private Timer ghostTimer;
    private Timer teleportTimer;
    private Random random = new Random();
    private int lives = 1;

    /**
     * plays game
     */
    public PlayGame(){
        super(GameBoard.MAZE.length,GameBoard.MAZE[0].length());

        pacMan = new PacMan(7,10);//creates pacman

        ghosts = new Ghosts[4]; //creates ghosts array
        //creates each individual ghost and position
        ghosts[0] = new Ghosts(1,1, Color.RED);
        ghosts[1]= new Ghosts(1,19,Color.PINK);
        ghosts[2]=new Ghosts(13,1,Color.CYAN);
        ghosts[3]=new Ghosts(13,19,Color.ORANGE);
        //pacman timer
        pacManTimer = new Timer(140,new TimerListener());

        //ghost timer
        ghostTimer = new Timer(350,new TimerListener());
        //teleport timer
        teleportTimer = new Timer(10000,new TimerListener());
        //collects starting dot
        collectDot();
        //listener
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if(gameOver){ //resets game if enter is pressed
                    if(e.getKeyCode()==KeyEvent.VK_ENTER){
                        resetGame();
                    }
                    return;
                }
                switch (e.getKeyCode()){
                    case KeyEvent.VK_UP://changes direction based on arrow key entered(inverted)
                            pacMan.setDirection(1, 0);
                        break;
                    case KeyEvent.VK_DOWN:
                        pacMan.setDirection(-1,0);
                        break;
                    case KeyEvent.VK_LEFT:
                        pacMan.setDirection(0,1);
                        break;
                    case KeyEvent.VK_RIGHT:
                        pacMan.setDirection(0,-1);
                        break;
                }
            }

        });
        //starts all timers
        pacManTimer.start();
        ghostTimer.start();
        teleportTimer.start();
    }

    /**
     * collects dot and adds to score
     */
    private void collectDot(){
        if(collectDot(pacMan.getRow(),pacMan.getCol())){
            score+=10;
        }
        if(score>=1570){ //validation check for win
            endGame(" YOU WIN");
        }
    }

    /**
     * ends game
     * @param message
     */
    private void endGame(String message){
        if(!gameOver){
            gameOver=true;
            gameOverMessage = message;
            //stops timers
            pacManTimer.stop();
            ghostTimer.stop();
            teleportTimer.stop();
            repaint();
        }
    }

    /**
     * resets the game after a round
     */
    private void resetGame(){
        score=0;
        gameOver=false;
        gameOverMessage="";
        lives=1;
        resetBoard();

        pacMan.reset();
        ghosts[0].reset(1,1);
        ghosts[1].reset(1,19);
        ghosts[2].reset(13,1);
        ghosts[3].reset(13,19);

        collectDot();
        //starts timers
        pacManTimer.start();
        ghostTimer.start();
        teleportTimer.start();
        repaint();
    }

    /**
     * checks if pacman and a ghost collide
     */
    private void checkCollision(){
        for(Ghosts ghost: ghosts){//checks all ghosts
            if(pacMan.getRow()==ghost.getRow()&&pacMan.getCol()==ghost.getCol()){
                lives--;
                pacMan.reset();
                if(lives==0) {
                    endGame(" YOU LOSE");
                }
                break;
            }
        }
    }

    /**
     * teleports pacman and ghosts
     */
    private void telportCharacters(){
        ArrayList<int[]> validPositions = new ArrayList<>();

        //finds all walkable positons
        for(int i = 0; i < getRows();i++){
            for(int j = 0; j < getCols();j++){
                if(isWalkable(i,j)){
                    validPositions.add(new int[]{i,j});
                }
            }
        }
        //teleport pacman
        int pacChoice = random.nextInt(validPositions.size());
        int[] pacPosition = validPositions.get(pacChoice);
        pacMan.resetPosition(pacPosition[0],pacPosition[1]);
        //teleport ghosts
        for(Ghosts ghost : ghosts){
            int ghostChoice = random.nextInt(validPositions.size());
            int[] ghostPosition = validPositions.get(ghostChoice);
            ghost.reset(ghostPosition[0],ghostPosition[1]);
        }
        //checks for collisions
        checkCollision();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        //draw pacman
        pacMan.draw(g);

        //draw ghosts
        for(Ghosts ghosts: ghosts){
            ghosts.drawGhost(g);
        }
        //for the score display in top left
        g.setColor(Color.WHITE);
        g.drawString("Score: "+score,10,18);
        g.drawString("Lives: "+lives,80,18);

        //gameover screen
        if(gameOver){
            g.setColor(Color.red);
            g.setFont(new Font("Arial",Font.BOLD,35));
            //prints gameover and the win or lose in red
            String message = "GAME OVER"+gameOverMessage;

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString(message,getWidth()/5-20,40);
            //prints final score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial",Font.BOLD,20));
            String finalScore = "Final Score: " + score;
            g.drawString(finalScore,getWidth()/2-90,80);
            //enter again is printed
            g.setFont(new Font("Arial",Font.BOLD,18));
            g.drawString("Press ENTER To Play Again",getWidth()/3-40,getHeight()/2);
        }

    }
    class TimerListener implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            if(gameOver){
                return;
            }
            if(e.getSource()==pacManTimer){
                //moves pacman with timer
                pacMan.move(PlayGame.this);
                collectDot();
                if(!gameOver){
                    checkCollision();
                }
            }
            else if (e.getSource()==ghostTimer){
                //moves ghosts with timer
                for(Ghosts ghost:ghosts){
                    ghost.move(PlayGame.this);
                    checkCollision();
                    if(gameOver){
                        break;
                    }
                }
            }
            else if(e.getSource()==teleportTimer){
                //teleports characters with the timer
                telportCharacters();
            }
            repaint();
        }
    }
    public static void main(String[] args){
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                //all for the frame
                JFrame frame = new JFrame("PacMan");
                PlayGame game = new PlayGame();
                frame.add(game);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
                frame.pack();
            }
        });
    }
}