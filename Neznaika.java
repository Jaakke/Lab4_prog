package characters;

import environment.Environment;

public class Neznaika extends Character {

    public Neznaika() {
        super("Незнайка", Math.random() < 0.5
                ? CharacterState.RUNNING
                : CharacterState.SEARCHING);
    }

    @Override
    public void act(Environment env) {
        System.out.println("Незнайка, видимо, убежал.");
    }
}