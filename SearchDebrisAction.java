package actions;

import environment.Environment;
import characters.Passerby;

import java.util.Random;

public class SearchDebrisAction implements Action {

    private final Environment env;

    public RescueAction(Environment env) {
        this.env = env;
    }

    @Override
    public void execute() {
        Random random = new Random();
        int count = random.nextInt(3) + 1;

        for (int i = 0; i < count; i++) {
            Passerby p = new Passerby("Обломок " + (i + 1));
            env.addCharacter(p);
            p.act(env);
        }
    }
}