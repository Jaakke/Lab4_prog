package characters;

import environment.Environment;

public class Svistulkin extends Policeman {

    public Svistulkin() {
        super("Свистулькин", "милиционер", CharacterState.RUNNING);
    }

    @Override
    public void act(Environment env) {
        if (Math.random() < 0.5) {
            setState(CharacterState.SLEEPING);
            System.out.println("Свистулькин уснул в чужой постели.");
        }
    }
}