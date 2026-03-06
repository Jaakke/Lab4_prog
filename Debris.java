package items;

public class Debris extends Item {
    private final int weight;

    public Debris(int id, int weight) {
        super(id);
        this.weight = weight;
    }

    public int getWeight() {
        return weight;
    }
}