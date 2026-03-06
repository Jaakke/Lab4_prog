package actions;

import environment.Environment;
import characters.Passerby;

import java.util.Random;

public class CallPasserbyAction implements Action {
    private final Environment env;

    public CallPasserbyAction(Environment env) {
        this.env = env;
    }

    @Override
    public void execute() {
        Random random = new Random();
        int count = random.nextInt(5) + 1;
        
        System.out.println("Созвано прохожих: " + count);

        for (int i = 0; i < count; i++) {
            Passerby p = new Passerby("Прохожий " + (i + 1));
            env.addCharacter(p);
            System.out.println(p.getName() + " прибыл на помощь");
        }
    }
}