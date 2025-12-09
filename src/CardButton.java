import javax.swing.*;
import java.awt.*;

public class CardButton extends JButton {
    private static final Color HIDDEN_COLOR = new Color(70, 130, 180); // Azul
    private static final Color SHOWN_COLOR = new Color(245, 245, 245); // Blanco grisáceo
    private static final Color MATCHED_COLOR = new Color(152, 251, 152); // Verde claro
    private static final Color TEXT_COLOR = new Color(50, 50, 50); // Gris oscuro para texto
    
    private final Card card;
    private boolean isMatched;
    
    public CardButton(Card card) {
        this.card = card;
        this.isMatched = card.isMatched();
        
        // Configurar botón
        setFont(new Font("Arial", Font.BOLD, 24));
        setFocusPainted(false);
        setBorder(BorderFactory.createLineBorder(new Color(100, 100, 100), 2));
        setForeground(TEXT_COLOR); // Color del texto
        
        updateAppearance();
    }
    
    public void updateAppearance() {
        if (card.isMatched()) {
            setBackground(MATCHED_COLOR);
            setText(card.getValue());
            setEnabled(false);
            setBorder(BorderFactory.createLineBorder(new Color(0, 150, 0), 3)); // Borde verde
        } else if (card.isFlipped()) {
            setBackground(SHOWN_COLOR);
            setText(card.getValue());
            setBorder(BorderFactory.createLineBorder(new Color(70, 130, 180), 2)); // Borde azul
        } else {
            setBackground(HIDDEN_COLOR);
            setText("?");
            setForeground(Color.WHITE); // Texto blanco para el signo de pregunta
            setBorder(BorderFactory.createLineBorder(new Color(50, 100, 150), 2)); // Borde azul oscuro
        }
    }
    
    public Card getCard() {
        return card;
    }
    
    public void setMatched(boolean matched) {
        this.isMatched = matched;
        updateAppearance();
    }
    
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(80, 80);
    }
    
    @Override
    public Dimension getMaximumSize() {
        return new Dimension(80, 80);
    }
    
    @Override
    public Dimension getMinimumSize() {
        return new Dimension(60, 60);
    }
}