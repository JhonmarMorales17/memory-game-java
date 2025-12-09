import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Timer;
import java.util.TimerTask;

public class GameController {
    private GameModel model;
    private GameView view;
    private Score scoreSystem;
    private Timer gameTimer;
    private CardButton firstButton;
    private CardButton secondButton;
    private Timer flipBackTimer;
    
    public GameController(GameModel model, GameView view, Score scoreSystem) {
        this.model = model;
        this.view = view;
        this.scoreSystem = scoreSystem;
        
        setupListeners();
        initializeGame();
    }
    
    private void setupListeners() {
        // Listener para nuevo juego
        view.addNewGameListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startNewGame();
            }
        });
        
        // Listener para ver puntuaciones
        view.addScoresListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showScores();
            }
        });
        
        // Listener para cambio de dificultad
        view.addDifficultyListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startNewGame();
            }
        });
    }
    
    private void initializeGame() {
        startNewGame();
        view.setVisible(true);
    }
    
    private void startNewGame() {
        // Detener timers anteriores
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        if (flipBackTimer != null) {
            flipBackTimer.cancel();
        }
        
        // Obtener dificultad seleccionada
        String difficulty = (String) view.getDifficultyCombo().getSelectedItem();
        int gridSize = 4; // Por defecto fácil
        
        if (difficulty != null) {
            if (difficulty.contains("Medio")) gridSize = 6;
            else if (difficulty.contains("Difícil")) gridSize = 8;
        }
        
        // Inicializar modelo
        model.initializeGame(gridSize);
        
        // Configurar vista
        view.clearGamePanel();
        view.setGamePanelLayout(gridSize, gridSize);
        
        // Crear botones para cada carta
        for (int i = 0; i < model.getGridSize() * model.getGridSize(); i++) {
            Card card = model.getCard(i);
            CardButton button = new CardButton(card);
            
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    handleCardClick(button);
                }
            });
            
            view.addCardButton(button);
        }
        
        // Reiniciar selección
        firstButton = null;
        secondButton = null;
        
        // Actualizar información del juego
        updateGameInfo();
        
        // Iniciar timer del juego
        view.startTimer();
        startGameTimer();
        
        view.pack();
        view.setLocationRelativeTo(null);
    }
    
    private void handleCardClick(CardButton button) {
        Card card = button.getCard();
        int cardIndex = getCardIndex(card);
        
        if (model.selectCard(cardIndex)) {
            button.updateAppearance();
            updateGameInfo();
            
            if (model.isGameFinished()) {
                endGame();
                return;
            }
            
            if (firstButton == null) {
                firstButton = button;
            } else if (secondButton == null) {
                secondButton = button;
                
                // Comprobar si las cartas coinciden
                if (!firstButton.getCard().equals(secondButton.getCard())) {
                    // Esperar y luego voltear las cartas (más tiempo para verlas)
                    flipBackTimer = new Timer();
                    flipBackTimer.schedule(new TimerTask() {
                        @Override
                        public void run() {
                            SwingUtilities.invokeLater(() -> {
                                model.clearSelection();
                                firstButton.updateAppearance();
                                secondButton.updateAppearance();
                                firstButton = null;
                                secondButton = null;
                                updateGameInfo();
                            });
                        }
                    }, 1500); // 1.5 segundos para ver las cartas
                } else {
                    // Las cartas coinciden
                    firstButton.setMatched(true);
                    secondButton.setMatched(true);
                    
                    // Pequeña pausa antes de limpiar la selección
                    Timer successTimer = new Timer();
                    successTimer.schedule(new TimerTask() {
                        @Override
                        public void run() {
                            SwingUtilities.invokeLater(() -> {
                                firstButton = null;
                                secondButton = null;
                                updateGameInfo();
                                
                                // Verificar si el juego terminó
                                if (model.isGameFinished()) {
                                    endGame();
                                }
                            });
                        }
                    }, 500);
                }
            }
        }
    }
    
    private int getCardIndex(Card card) {
        // Buscar el índice de la carta en el modelo
        for (int i = 0; i < model.getGridSize() * model.getGridSize(); i++) {
            Card currentCard = model.getCard(i);
            if (currentCard != null && currentCard.equals(card) && 
                currentCard.getId() == card.getId()) {
                return i;
            }
        }
        return -1;
    }
    
    private void updateGameInfo() {
        view.updateGameInfo(
            model.getAttempts(),
            model.getMatchedPairs(),
            model.getTotalPairs(),
            model.getScore()
        );
    }
    
    private void startGameTimer() {
        gameTimer = new Timer();
        gameTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                view.updateTimeDisplay();
                if (model.isGameFinished()) {
                    gameTimer.cancel();
                }
            }
        }, 0, 1000);
    }
    
    private void endGame() {
        view.stopTimer();
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        if (flipBackTimer != null) {
            flipBackTimer.cancel();
        }
        
        int score = model.getScore();
        long time = model.getElapsedTime();
        int minutes = (int) (time / 60000);
        int seconds = (int) ((time % 60000) / 1000);
        
        String message = String.format(
            "<html><div style='text-align: center;'>" +
            "<h2 style='color: #2E8B57;'>¡FELICIDADES!</h2>" +
            "<p>Has completado el juego de memoria.</p><br>" +
            "<table align='center' cellpadding='5'>" +
            "<tr><td><b>Parejas encontradas:</b></td><td>%d/%d</td></tr>" +
            "<tr><td><b>Intentos realizados:</b></td><td>%d</td></tr>" +
            "<tr><td><b>Tiempo total:</b></td><td>%02d:%02d</td></tr>" +
            "<tr><td><b>Puntuación final:</b></td><td style='font-size: 16px; color: #2E8B57;'><b>%d puntos</b></td></tr>" +
            "</table><br>" +
            "<p>¿Quieres guardar tu puntuación en el ranking?</p>" +
            "</div></html>",
            model.getMatchedPairs(), model.getTotalPairs(),
            model.getAttempts(),
            minutes, seconds,
            score
        );
        
        int option = JOptionPane.showConfirmDialog(
            view, message, "🎉 Juego Completado 🎉", 
            JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE
        );
        
        if (option == JOptionPane.YES_OPTION) {
            String playerName = null;
            while (playerName == null || playerName.trim().isEmpty()) {
                playerName = view.showInputDialog(
                    "<html>Introduce tu nombre para el ranking:<br>" +
                    "(máximo 15 caracteres)</html>"
                );
                
                if (playerName == null) {
                    break; // El usuario canceló
                }
                
                playerName = playerName.trim();
                if (playerName.length() > 15) {
                    playerName = playerName.substring(0, 15);
                }
                
                if (!playerName.isEmpty()) {
                    scoreSystem.addScore(playerName, score);
                    view.showMessage(
                        "<html>¡Puntuación guardada exitosamente!<br>" +
                        "Jugador: <b>" + playerName + "</b><br>" +
                        "Puntuación: <b>" + score + " puntos</b></html>", 
                        "Nice! Éxito", 
                        JOptionPane.INFORMATION_MESSAGE
                    );
                } else {
                    view.showMessage(
                        "Debes introducir un nombre válido.",
                        "! Advertencia",
                        JOptionPane.WARNING_MESSAGE
                    );
                }
            }
        }
    }
    
    private void showScores() {
        ScoreDialog dialog = new ScoreDialog(view, scoreSystem);
        dialog.setVisible(true);
    }
}