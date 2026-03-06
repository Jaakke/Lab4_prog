package characters;

import environment.Environment;
import java.util.Objects;

public abstract class Character {
    private final String name;
    private CharacterState state;

    protected Character(String name, CharacterState state) {
        this.name = name;
        this.state = state;
    }

    public String getName() {
        return name;
    }

    public CharacterState getState() {
        return state;
    }

    public void setState(CharacterState state) {
        this.state = state;
        System.out.println(name + " теперь находится в состоянии " + state);
    }

    public abstract void act(Environment env);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Character that)) return false;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name + " (" + state + ")";
    }
}