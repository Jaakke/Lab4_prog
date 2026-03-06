package characters;

public abstract class Policeman extends Character implements Observable {
    private final String rank;

    protected Policeman(String name, String rank, CharacterState state) {
        super(name, state);
        this.rank = rank;
    }

    @Override
    public void observe() {
        System.out.println(getName() + " наблюдает за экранами.");
    }

    public String getRank() {
        return rank;
    }
}