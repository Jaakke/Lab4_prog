package items;

public class Helmet extends Item {
    private final String ownerName;

    public Helmet(int id, String ownerName) {
        super(id);
        this.ownerName = ownerName;
    }

    @Override
    public String toString() {
        return "Каска милиционера " + ownerName;
    }
}