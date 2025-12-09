import javax.swing.SwingUtilities;

public class MemoryGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                javax.swing.UIManager.setLookAndFeel(
                    javax.swing.UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            //componentes MVC
            GameModel model = new GameModel();
            GameView view = new GameView();
            Score scoreSystem = new Score();
            
            //controlador
            new GameController(model, view, scoreSystem);
        });
    }
}