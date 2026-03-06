package actions;

import characters.Karaulkin;
import characters.CharacterState;

public class TVScreenAction implements Action {

    private final Karaulkin karaulkin;

    public TVScreenAction(Karaulkin karaulkin) {
        this.karaulkin = karaulkin;
    }

    @Override
    public void execute() {
        if (karaulkin.getState() != CharacterState.WATCHING) {
            return;
        }
        karaulkin.observe();
    }
}