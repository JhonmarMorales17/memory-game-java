import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameModel {
    private List<Card> cards;
    private Card firstSelected;
    private Card secondSelected;
    private int matchedPairs;
    private int attempts;
    private int totalPairs;
    private long startTime;
    private long elapsedTime;
    private boolean gameStarted;
    private boolean gameFinished;
    
    public GameModel() {
        resetGame();
    }
    
    public void initializeGame(int gridSize) {
        resetGame();
        this.totalPairs = (gridSize * gridSize) / 2;
        generateCards(gridSize);
        shuffleCards();
        this.gameStarted = true;
        this.startTime = System.currentTimeMillis();
    }
    
    private void generateCards(int gridSize) {
        int totalCards = gridSize * gridSize;
        cards = new ArrayList<>();
        
        // USAR LETRAS Y NÚMEROS EN LUGAR DE EMOJIS
        String[] symbols = getSymbolsForGrid(gridSize);
        
        for (int i = 0; i < totalCards / 2; i++) {
            String symbol = symbols[i % symbols.length];
            cards.add(new Card(i * 2, symbol));
            cards.add(new Card(i * 2 + 1, symbol));
        }
    }
    
    private String[] getSymbolsForGrid(int gridSize) {
        int pairsNeeded = (gridSize * gridSize) / 2;
        
        if (pairsNeeded <= 8) {
            // Para grids pequeños: letras mayúsculas
            return new String[]{"A", "B", "C", "D", "E", "F", "G", "H"};
        } else if (pairsNeeded <= 18) {
            // Para grids medianos: letras y números
            return new String[]{
                "A", "B", "C", "D", "E", "F", "G", "H", "I", "J",
                "K", "L", "M", "N", "O", "P", "Q", "R"
            };
        } else {
            // Para grids grandes: letras, números y símbolos
            return new String[]{
                "A", "B", "C", "D", "E", "F", "G", "H", "I", "J",
                "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T",
                "U", "V", "W", "X", "Y", "Z", "1", "2", "3", "4",
                "5", "6", "7", "8", "9", "0"
            };
        }
    }
    
    private void shuffleCards() {
        Collections.shuffle(cards);
    }
    
    public boolean selectCard(int index) {
        if (index < 0 || index >= cards.size()) return false;
        
        Card card = cards.get(index);
        
        if (card.isMatched() || card.isFlipped() || gameFinished) return false;
        
        if (firstSelected == null) {
            firstSelected = card;
            card.flip();
            return true;
        } else if (secondSelected == null) {
            secondSelected = card;
            card.flip();
            attempts++;
            
            if (firstSelected.equals(secondSelected)) {
                firstSelected.setMatched(true);
                secondSelected.setMatched(true);
                matchedPairs++;
                
                if (matchedPairs == totalPairs) {
                    gameFinished = true;
                    elapsedTime = System.currentTimeMillis() - startTime;
                }
                
                firstSelected = null;
                secondSelected = null;
            }
            return true;
        }
        return false;
    }
    
    public void clearSelection() {
        if (firstSelected != null && secondSelected != null && 
            !firstSelected.equals(secondSelected)) {
            firstSelected.flip();
            secondSelected.flip();
        }
        firstSelected = null;
        secondSelected = null;
    }
    
    public Card getCard(int index) {
        if (index >= 0 && index < cards.size()) {
            return cards.get(index);
        }
        return null;
    }
    
    public int getGridSize() {
        return (int) Math.sqrt(cards.size());
    }
    
    public void resetGame() {
        cards = new ArrayList<>();
        firstSelected = null;
        secondSelected = null;
        matchedPairs = 0;
        attempts = 0;
        totalPairs = 0;
        gameStarted = false;
        gameFinished = false;
        elapsedTime = 0;
    }
    
    // Getters
    public int getMatchedPairs() { return matchedPairs; }
    public int getAttempts() { return attempts; }
    public int getTotalPairs() { return totalPairs; }
    public long getElapsedTime() { 
        if (gameStarted && !gameFinished) {
            return System.currentTimeMillis() - startTime;
        }
        return elapsedTime;
    }
    public boolean isGameFinished() { return gameFinished; }
    public boolean isGameStarted() { return gameStarted; }
    public int getScore() {
        if (totalPairs == 0) return 0;
        long timeBonus = Math.max(0, 10000 - (elapsedTime / 1000));
        int accuracyBonus = (int)((matchedPairs / (double)Math.max(1, attempts)) * 1000);
        return (matchedPairs * 100) + (int)(timeBonus / 10) + accuracyBonus;
    }
}