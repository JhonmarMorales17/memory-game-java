import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class ScoreDialog extends JDialog {
    public ScoreDialog(JFrame parent, Score scoreSystem) {
        super(parent, "🏆 Mejores Puntuaciones 🏆", true);
        setLayout(new BorderLayout());
        setSize(500, 400);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(new Color(245, 245, 245));
        
        // Título
        JLabel titleLabel = new JLabel("TOP 10 MEJORES PUNTUACIONES", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(70, 130, 180));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        add(titleLabel, BorderLayout.NORTH);
        
        // Crear tabla de puntuaciones
        String[] columnNames = {"Posición", "Jugador", "Puntuación"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer la tabla no editable
            }
        };
        
        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.setSelectionBackground(new Color(220, 240, 255));
        table.setGridColor(new Color(220, 220, 220));
        table.setShowGrid(true);
        
        // Estilizar el encabezado de la tabla
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 14));
        header.setBackground(new Color(70, 130, 180));
        header.setForeground(Color.WHITE);
        header.setReorderingAllowed(false);
        
        // Obtener top 10 puntuaciones
        List<Map.Entry<String, Integer>> topScores = scoreSystem.getTopScores(10);
        
        if (topScores.isEmpty()) {
            model.addRow(new Object[]{"-", "No hay puntuaciones aún", "-"});
        } else {
            for (int i = 0; i < topScores.size(); i++) {
                Map.Entry<String, Integer> entry = topScores.get(i);
                
                // Colores para los primeros puestos
                Object[] rowData;
                if (i == 0) {
                    rowData = new Object[]{"1st " + (i + 1), entry.getKey(), entry.getValue() + " pts"};
                } else if (i == 1) {
                    rowData = new Object[]{"2nd " + (i + 1), entry.getKey(), entry.getValue() + " pts"};
                } else if (i == 2) {
                    rowData = new Object[]{"3rd " + (i + 1), entry.getKey(), entry.getValue() + " pts"};
                } else {
                    rowData = new Object[]{i + 1, entry.getKey(), entry.getValue() + " pts"};
                }
                
                model.addRow(rowData);
            }
        }
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        add(scrollPane, BorderLayout.CENTER);
        
        // Botón de cerrar
        JButton closeButton = new JButton("Cerrar");
        closeButton.setFont(new Font("Arial", Font.BOLD, 14));
        closeButton.setBackground(new Color(220, 220, 220));
        closeButton.setForeground(Color.BLACK);
        closeButton.setFocusPainted(false);
        closeButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY, 1),
            BorderFactory.createEmptyBorder(8, 25, 8, 25)
        ));
        closeButton.addActionListener(e -> dispose());
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}