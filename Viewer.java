import javax.swing.JFrame;

public class Viewer {

    public Viewer() {
        Controller controller = new Controller(this);
        Model model = controller.getModel();
        Canvas canvas = new Canvas(model);

        JFrame frame = new JFrame("TicTacToe Game by Arthur van Hoff");
        frame.setSize(600, 600);
        frame.setLocation(500, 200);
        frame.add(canvas);
        frame.setVisible(true);

    }
}
