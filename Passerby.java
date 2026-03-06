package characters;

import environment.Environment;

public class Passerby extends Character {

    public Passerby(String name) {  
        super(name, CharacterState.SEARCHING);
    }

    @Override
    public void act(Environment env) {
        System.out.println(getName() + " помогает разбирать завалы.");
    }
}