
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameView extends JFrame {
    private JPanel gamePanel;
    private JPanel controlPanel;
    private JLabel attemptsLabel;
    private JLabel pairsLabel;
    private JLabel timeLabel;
    private JLabel scoreLabel;
    private JButton newGameButton;
    private JButton scoresButton;
    private JComboBox<String> difficultyCombo;
    private Timer gameTimer;
    
    public GameView() {
        setTitle("Memory Game - Juego de Memoria");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(600, 700));
        
        initComponents();
        pack();
        setLocationRelativeTo(null);
    }
    
    private void initComponents() {
        // Panel superior para información del juego
        JPanel infoPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        attemptsLabel = new JLabel("Intentos: 0", SwingConstants.CENTER);
        pairsLabel = new JLabel("Parejas: 0/0", SwingConstants.CENTER);
        timeLabel = new JLabel("Tiempo: 00:00", SwingConstants.CENTER);
        scoreLabel = new JLabel("Puntuación: 0", SwingConstants.CENTER);
        
        attemptsLabel.setFont(new Font("Arial", Font.BOLD, 14));
        pairsLabel.setFont(new Font("Arial", Font.BOLD, 14));
        timeLabel.setFont(new Font("Arial", Font.BOLD, 14));
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        infoPanel.add(attemptsLabel);
        infoPanel.add(pairsLabel);
        infoPanel.add(timeLabel);
        infoPanel.add(scoreLabel);
        
        add(infoPanel, BorderLayout.NORTH);
        
        // Panel central para el juego
        gamePanel = new JPanel();
        gamePanel.setLayout(new GridLayout(4, 4, 5, 5));
        gamePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        gamePanel.setBackground(new Color(240, 240, 240));
        
        JScrollPane scrollPane = new JScrollPane(gamePanel);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);
        
        // Panel inferior para controles
        controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        difficultyCombo = new JComboBox<>(new String[]{"Fácil (4x4)", "Medio (6x6)", "Difícil (8x8)"});
        difficultyCombo.setFont(new Font("Arial", Font.PLAIN, 14));
        
        newGameButton = new JButton("Nuevo Juego");
        newGameButton.setFont(new Font("Arial", Font.BOLD, 14));
        
        scoresButton = new JButton("Mejores Puntuaciones");
        scoresButton.setFont(new Font("Arial", Font.BOLD, 14));
        
        controlPanel.add(new JLabel("Dificultad:"));
        controlPanel.add(difficultyCombo);
        controlPanel.add(newGameButton);
        controlPanel.add(scoresButton);
        
        add(controlPanel, BorderLayout.SOUTH);
        
        // Configurar timer para actualizar el tiempo
        gameTimer = new Timer(1000, e -> updateTimeDisplay());
    }
    
    public void setGamePanelLayout(int rows, int cols) {
        gamePanel.setLayout(new GridLayout(rows, cols, 5, 5));
        gamePanel.revalidate();
        gamePanel.repaint();
    }
    
    public void clearGamePanel() {
        gamePanel.removeAll();
        gamePanel.revalidate();
        gamePanel.repaint();
    }
    
    public void addCardButton(CardButton button) {
        gamePanel.add(button);
    }
    
    public void updateGameInfo(int attempts, int matchedPairs, int totalPairs, int score) {
        attemptsLabel.setText("Intentos: " + attempts);
        pairsLabel.setText("Parejas: " + matchedPairs + "/" + totalPairs);
        scoreLabel.setText("Puntuación: " + score);
    }
    
    public void updateTimeDisplay() {
        // Este método será llamado por el controlador
        SwingUtilities.invokeLater(() -> {
            timeLabel.setText("Tiempo: " + formatTime(System.currentTimeMillis()));
        });
    }
    
    private String formatTime(long milliseconds) {
        long seconds = milliseconds / 1000;
        long minutes = seconds / 60;
        seconds = seconds % 60;
        return String.format("%02d:%02d", minutes, seconds);
    }
    
    public void startTimer() {
        gameTimer.start();
    }
    
    public void stopTimer() {
        gameTimer.stop();
    }
    
    public void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }
    
    public String showInputDialog(String message) {
        return JOptionPane.showInputDialog(this, message, "Nueva Puntuación", 
                                          JOptionPane.QUESTION_MESSAGE);
    }
    
    // Getters para componentes
    public JButton getNewGameButton() { return newGameButton; }
    public JButton getScoresButton() { return scoresButton; }
    public JComboBox<String> getDifficultyCombo() { return difficultyCombo; }
    
    // Métodos para agregar listeners
    public void addNewGameListener(ActionListener listener) {
        newGameButton.addActionListener(listener);
    }
    
    public void addScoresListener(ActionListener listener) {
        scoresButton.addActionListener(listener);
    }
    
    public void addDifficultyListener(ActionListener listener) {
        difficultyCombo.addActionListener(listener);
    }
}