package exceptions;

public class SearchException extends Exception {
    @Override
    public String getMessage() {
        return "Поиски не дали результата.";
    }
}