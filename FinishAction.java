package actions;

public class FinishAction implements Action {
    @Override
    public void execute() {
        System.out.println("Сценарий завершён");
    }
}