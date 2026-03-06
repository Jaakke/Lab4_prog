package actions;

import characters.Karaulkin;
import characters.CharacterState;

public class RunAction implements Action {

    private final Karaulkin karaulkin;

    public RunAction(Karaulkin karaulkin) {
        this.karaulkin = karaulkin;
    }

    @Override
    public void execute() {
        karaulkin.setState(CharacterState.RUNNING);
        System.out.println("Караулькин выбегает на улицу.");
    }
}