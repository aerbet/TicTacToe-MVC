import javax.swing.JPanel;
import java.awt.Color;

public class Canvas extends JPanel {
    private Model model;

    public Canvas(Model model) {
        this.model = model;

        setBackground(Color.RED);
    }
}
