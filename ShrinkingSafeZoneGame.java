import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.*;

public class ShrinkingSafeZoneGame extends JFrame {
    private JPanel gamePanel;
    private JButton startButton, restartButton;
    private JTextArea instructionLabel; 
    private JLabel scoreLabel;
    private Timer timer;
    private int circleX, circleY, circleSize, score, highScore;
    private Random random;

    public ShrinkingSafeZoneGame() {
        setTitle("Shrinking Safe Zone Game");
        setExtendedState(JFrame.MAXIMIZED_BOTH); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true); 
        setLayout(null); 

        getContentPane().setBackground(Color.BLACK);

        random = new Random();
        score = 0;
        highScore = 0;

        instructionLabel = new JTextArea("1. Click inside the shrinking circle before it disappears.\n"
                + "2. Press Start to begin the game.\n"
                + "3. Try to score as many points as possible before the circle disappears.");
        instructionLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 24)); 
        instructionLabel.setForeground(Color.WHITE); 
        instructionLabel.setBackground(Color.BLACK); 
        instructionLabel.setWrapStyleWord(true); 
        instructionLabel.setLineWrap(true);
        instructionLabel.setEditable(false); 
        instructionLabel.setBounds(0, 0, 600, 200); 
        add(instructionLabel);

        startButton = new JButton("Start Game");
        startButton.setFont(new Font("Arial", Font.BOLD, 24));
        add(startButton);

        restartButton = new JButton("Restart Game");
        restartButton.setFont(new Font("Arial", Font.BOLD, 24)); 
        restartButton.setVisible(false);
        add(restartButton);

        scoreLabel = new JLabel();
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 24)); 
        scoreLabel.setForeground(Color.WHITE); 
        scoreLabel.setVisible(false);
        add(scoreLabel);

        gamePanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.RED);
                g.fillOval(circleX, circleY, circleSize, circleSize);
            }
        };
        gamePanel.setBackground(Color.BLACK); 
        gamePanel.setVisible(false);
        gamePanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                int mouseX = e.getX();
                int mouseY = e.getY();
                if (isInsideCircle(mouseX, mouseY)) {
                    score++;
                    resetCircle();
                }
            }
        });
        add(gamePanel);

        startButton.addActionListener(e -> {
            startGame();
        });

        restartButton.addActionListener(e -> {
            restartGame();
        });

        setLocationRelativeTo(null);

        updateComponentBounds();
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                updateComponentBounds();
            }
        });
    }
    private void startGame() {
        instructionLabel.setVisible(false);
        startButton.setVisible(false);
        gamePanel.setVisible(true);
        resetCircle();
        score = 0;

        timer = new Timer(50, new ActionListener() { 
            public void actionPerformed(ActionEvent e) {
                if (circleSize > 0) {
                    circleSize -= 3; 
                    repaint();
                } else {
                    timer.stop();
                    endGame();
                }
            }
        });
        timer.start();
    }

    private void restartGame() {
        restartButton.setVisible(false);
        scoreLabel.setVisible(false);
        gamePanel.setVisible(true);
        startGame();
    }

    private void endGame() {
        gamePanel.setVisible(false);
        restartButton.setVisible(true);
        scoreLabel.setVisible(true);
        if (score > highScore) {
            highScore = score;
        }
        scoreLabel.setText("Game Over! Score: " + score + " | High Score: " + highScore);
    }

    private void resetCircle() {
        circleSize = 100; 
        circleX = random.nextInt(gamePanel.getWidth() - circleSize);
        circleY = random.nextInt(gamePanel.getHeight() - circleSize);
        repaint();
    }

    private boolean isInsideCircle(int x, int y) {
        int centerX = circleX + circleSize / 2;
        int centerY = circleY + circleSize / 2;
        int radius = circleSize / 2;
        return Math.pow(x - centerX, 2) + Math.pow(y - centerY, 2) <= Math.pow(radius, 2);
    }

    private void updateComponentBounds() {
        Dimension size = getSize();
        instructionLabel.setBounds(size.width / 2 - 300, 50, 600, 200); 
        startButton.setBounds(size.width / 2 - 100, size.height / 2 - 50, 200, 50); 
        restartButton.setBounds(size.width / 2 - 100, size.height / 2 - 50, 200, 50);
        scoreLabel.setBounds(size.width / 2 - 300, size.height / 2 - 150, 600, 50); 
        gamePanel.setBounds(0, 0, size.width, size.height); 
    }
    
    public static void main(String[] args) {
        ShrinkingSafeZoneGame game = new ShrinkingSafeZoneGame();
        game.setVisible(true);
    }
}
