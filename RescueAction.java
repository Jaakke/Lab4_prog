package actions;

import environment.Environment;

public class RescueAction implements Action {
    private Environment environment;
    
    public RescueAction(Environment environment) {
        this.environment = environment;
    }
    
    @Override
    public void execute() {
        System.out.println("Начинаются спасательные работы.");
    }
}