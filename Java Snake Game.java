/*
 * A single-file classic Snake game in Java using Swing.
 *
 * To run:
 * 1. Save this code as SnakeGame.java
 * 2. Open a terminal
 * 3. Run: java SnakeGame.java
 * (Requires JDK 11 or later, or compile with javac SnakeGame.java)
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Main application window for the Snake game.
 */
public class SnakeGame extends JFrame {

    public SnakeGame() {
        initUI();
    }

    private void initUI() {
        // Add the main game panel to the window
        add(new GamePanel());

        setTitle("Classic Snake Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack(); // Sizes the window to fit the preferred size of its subcomponents
        setLocationRelativeTo(null); // Centers the window
    }

    public static void main(String[] args) {
        // Run the game on the Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            JFrame ex = new SnakeGame();
            ex.setVisible(true);
        });
    }
}

/**
 * The main panel where the game logic and rendering happens.
 */
class GamePanel extends JPanel implements ActionListener {

    // --- Game Constants ---
    private static final int SCREEN_WIDTH = 400;
    private static final int SCREEN_HEIGHT = 400;
    private static final int TILE_SIZE = 20; // Size of each grid square
    private static final int GAME_UNITS = (SCREEN_WIDTH * SCREEN_HEIGHT) / (TILE_SIZE * TILE_SIZE);
    private static final int GAME_SPEED_DELAY = 120; // Lower is faster

    // --- Game State Variables ---
    private final List<Point> snakeBody = new ArrayList<>();
    private Point apple;
    private int applesEaten;
    private char direction = 'R'; // 'U', 'D', 'L', 'R'
    private boolean isRunning = false;
    private Timer timer;
    private final Random random;

    /**
     * Constructor: Sets up the game panel.
     */
    public GamePanel() {
        this.random = new Random();
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true); // Allows the panel to receive key events
        this.addKeyListener(new MyKeyAdapter());

        startGame();
    }

    /**
     * Initializes game state and starts the game loop.
     */
    public void startGame() {
        snakeBody.clear();
        // Start with a 3-part snake
        snakeBody.add(new Point(TILE_SIZE * 3, TILE_SIZE));
        snakeBody.add(new Point(TILE_SIZE * 2, TILE_SIZE));
        snakeBody.add(new Point(TILE_SIZE, TILE_SIZE));

        applesEaten = 0;
        direction = 'R'; // Start moving right
        spawnApple();

        isRunning = true;
        timer = new Timer(GAME_SPEED_DELAY, this);
        timer.start();
    }

    /**
     * Places a new apple on a random tile, not on the snake.
     */
    public void spawnApple() {
        boolean appleOnSnake;
        do {
            appleOnSnake = false;
            int x = random.nextInt((SCREEN_WIDTH / TILE_SIZE)) * TILE_SIZE;
            int y = random.nextInt((SCREEN_HEIGHT / TILE_SIZE)) * TILE_SIZE;
            apple = new Point(x, y);

            // Check if the new apple is on the snake
            for (Point snakePart : snakeBody) {
                if (snakePart.equals(apple)) {
                    appleOnSnake = true;
                    break;
                }
            }
        } while (appleOnSnake);
    }

    /**
     * This is the main rendering method, called by Swing.
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    /**
     * Custom drawing logic.
     */
    private void draw(Graphics g) {
        if (isRunning) {
            // Draw Apple
            g.setColor(Color.RED);
            g.fillOval(apple.x, apple.y, TILE_SIZE, TILE_SIZE);

            // Draw Snake
            for (int i = 0; i < snakeBody.size(); i++) {
                Point part = snakeBody.get(i);
                if (i == 0) {
                    g.setColor(new Color(0, 180, 0)); // Head
                } else {
                    g.setColor(new Color(45, 180, 0)); // Body
                }
                g.fillRect(part.x, part.y, TILE_SIZE, TILE_SIZE);
            }

            // Draw Score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Monospaced", Font.BOLD, 18));
            g.drawString("Score: " + applesEaten, 10, g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    /**
     * This method is called by the Timer every `GAME_SPEED_DELAY` milliseconds.
     * It's the main game loop.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (isRunning) {
            move();
            checkApple();
            checkCollisions();
        }
        repaint(); // Triggers `paintComponent` to redraw the screen
    }

    /**
     * Updates the position of the snake based on the current direction.
     */
    public void move() {
        // Move the body parts up
        for (int i = snakeBody.size() - 1; i > 0; i--) {
            snakeBody.get(i).setLocation(snakeBody.get(i - 1));
        }

        // Move the head
        Point head = snakeBody.get(0);
        switch (direction) {
            case 'U':
                head.y -= TILE_SIZE;
                break;
            case 'D':
                head.y += TILE_SIZE;
                break;
            case 'L':
                head.x -= TILE_SIZE;
                break;
            case 'R':
                head.x += TILE_SIZE;
                break;
        }
    }

    /**
     * Checks if the snake's head has hit the apple.
     */
    public void checkApple() {
        if (snakeBody.get(0).equals(apple)) {
            applesEaten++;
            // Add a new part to the snake (at the position of the last part)
            snakeBody.add(new Point(snakeBody.get(snakeBody.size() - 1)));
            spawnApple();
        }
    }

    /**
     * Checks if the snake has hit the walls or itself.
     */
    public void checkCollisions() {
        Point head = snakeBody.get(0);

        // Check if head hits walls
        if (head.x < 0 || head.x >= SCREEN_WIDTH || head.y < 0 || head.y >= SCREEN_HEIGHT) {
            isRunning = false;
        }

        // Check if head hits body
        for (int i = 1; i < snakeBody.size(); i++) {
            if (head.equals(snakeBody.get(i))) {
                isRunning = false;
                break;
            }
        }

        if (!isRunning) {
            timer.stop();
        }
    }

    /**
     * Displays the "Game Over" screen.
     */
    public void gameOver(Graphics g) {
        // Game Over text
        g.setColor(Color.RED);
        g.setFont(new Font("Monospaced", Font.BOLD, 60));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over", (SCREEN_WIDTH - metrics1.stringWidth("Game Over")) / 2, SCREEN_HEIGHT / 2);

        // Final Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Monospaced", Font.BOLD, 24));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Score: " + applesEaten, (SCREEN_WIDTH - metrics2.stringWidth("Score: " + applesEaten)) / 2, g.getFont().getSize());
        
        // (Optional) Add a "Press Enter to Restart" feature here
    }

    /**
     * Inner class to handle keyboard input.
     */
    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != 'R') {
                        direction = 'L';
                    }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') {
                        direction = 'R';
                    }
                    break;
                case KeyEvent.VK_UP:
                    if (direction != 'D') {
                        direction = 'U';
                    }
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != 'U') {
                        direction = 'D';
                    }
                    break;
            }
        }
    }
}