package actions;

import exceptions.PanicException;

public class FallAction implements Action {

    @Override
    public void execute() {
        if (Math.random() < 0.5) {
            throw new PanicException("Произошёл обвал в здании милиции!");
        }
    }
}