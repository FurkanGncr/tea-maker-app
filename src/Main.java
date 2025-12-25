import model.TeaMaker;
import view.TeaMakerView;
import controller.TeaMakerController;
import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {

                TeaMaker model = new TeaMaker();
                TeaMakerView view = new TeaMakerView();
                TeaMakerController controller = new TeaMakerController(model, view);

                System.out.println("===========================================");
                System.out.println("Tea Maker Application Started!");
                System.out.println("===========================================");
            }
        });
    }
}