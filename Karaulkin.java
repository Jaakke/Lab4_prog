package characters;

import environment.Environment;
import exceptions.PanicException;

public class Karaulkin extends Policeman {
    public Karaulkin() {
        super("Караулькин", "милиционер", CharacterState.WATCHING);
    }

    @Override
    public void act(Environment env) {
    }
}