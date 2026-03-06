package items;

public class TVScreen extends Item {

    public TVScreen(int id) {
        super(id);
    }

    public boolean showStreet() {
        return Math.random() < 0.3;
    }
}