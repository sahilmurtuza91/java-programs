package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private int birdY = 200;
    private int birdVelocity = 0;
    private boolean gameRunning = true;
    private Timer timer;

    public GamePanel() {
        setFocusable(true);
        timer = new Timer(20, this); // updates every 20 ms
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background
        g.setColor(Color.cyan);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Ground
        g.setColor(Color.green);
        g.fillRect(0, getHeight() - 50, getWidth(), 50);

        // Bird
        g.setColor(Color.red);
        g.fillOval(100, birdY, 30, 30);

        // Game Over Text
        if (!gameRunning) {
            g.setColor(Color.black);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Over!", 110, 200);
            g.setFont(new Font("Arial", Font.PLAIN, 16));
            g.drawString("Press R to Restart", 125, 230);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            birdVelocity += 1;     // gravity effect
            birdY += birdVelocity;

            if (birdY > getHeight() - 80 || birdY < 0) {
                gameRunning = false;
                timer.stop();
            }

            repaint();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameRunning && e.getKeyCode() == KeyEvent.VK_SPACE) {
            birdVelocity = -10; // fly up
        }

        if (!gameRunning && e.getKeyCode() == KeyEvent.VK_R) {
            // Restart game
            birdY = 200;
            birdVelocity = 0;
            gameRunning = true;
            timer.start();
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}
