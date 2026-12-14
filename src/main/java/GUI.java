import java.awt.*;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.*;

public class GUI extends JFrame {

    private static final long serialVersionUID = -6218820567019985015L;
    private final Map<JButton, Position> cells = new HashMap<>();
    private final Logic logic;

    public GUI(int size) {
        this.logic = new LogicImpl();
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setSize(100 * size, 100 * size);

        JPanel panel = new JPanel(new GridLayout(size, size));
        this.getContentPane().add(panel);

        ActionListener al = e -> {
            var jb = (JButton) e.getSource();
            var pos = this.cells.get(jb);
            if (this.logic.hit(pos)) {
                jb.setText("*");
                if (this.logic.isOver()) {
                    this.disableRectangle();
                }
            }
        };

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                var pos = new Position(j, i);
                final JButton jb = new JButton("");
                this.cells.put(jb, pos);
                jb.addActionListener(al);
                panel.add(jb);
            }
        }
        this.setVisible(true);
    }

    private void disableRectangle() {
        for (var entry : this.cells.entrySet()) {
            if (this.logic.isDisabled(entry.getValue())) {
                entry.getKey().setEnabled(false);
            }
        }
    }
}
