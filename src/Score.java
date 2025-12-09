
import java.io.*;
import java.util.*;

public class Score {
    private static final String SCORE_FILE = "scores.dat";
    private Map<String, Integer> bestScores;
    
    public Score() {
        bestScores = new TreeMap<>();
        loadScores();
    }
    
    public void addScore(String playerName, int score) {
        if (!bestScores.containsKey(playerName) || score > bestScores.get(playerName)) {
            bestScores.put(playerName, score);
            saveScores();
        }
    }
    
    public Map<String, Integer> getBestScores() {
        return new TreeMap<>(bestScores);
    }
    
    public List<Map.Entry<String, Integer>> getTopScores(int limit) {
        List<Map.Entry<String, Integer>> sortedScores = new ArrayList<>(bestScores.entrySet());
        sortedScores.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        
        if (limit > 0 && limit < sortedScores.size()) {
            return sortedScores.subList(0, limit);
        }
        return sortedScores;
    }
    
    private void loadScores() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SCORE_FILE))) {
            bestScores = (Map<String, Integer>) ois.readObject();
        } catch (FileNotFoundException e) {
            // Archivo no existe, se creará al guardar
            bestScores = new TreeMap<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading scores: " + e.getMessage());
            bestScores = new TreeMap<>();
        }
    }
    
    private void saveScores() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SCORE_FILE))) {
            oos.writeObject(bestScores);
        } catch (IOException e) {
            System.err.println("Error saving scores: " + e.getMessage());
        }
    }
}