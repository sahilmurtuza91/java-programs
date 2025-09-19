package game;

import javax.swing.JFrame;

public class Birdfly_game {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Bird Fly Game - Java");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        GamePanel panel = new GamePanel();
        frame.add(panel);
        frame.addKeyListener(panel);  // Listen for spacebar
        frame.setVisible(true);
    }
}
