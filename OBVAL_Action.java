package actions;

import events.OBVAL_Event;

public class OBVAL_Action implements Action {

    private final OBVAL_Event event;

    public OBVAL_Action(OBVAL_Event event) {
        this.event = event;
    }

    @Override
    public void execute() {
        System.out.println("Происходит событие: " + event.getDescription());
    }
}