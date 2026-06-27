import controller.InventoryController;
import model.Inventory;
import view.InventoryFrame;

public class Main {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        InventoryFrame view = new InventoryFrame();

        new InventoryController(inventory, view);

        view.setVisible(true);

    }
}

