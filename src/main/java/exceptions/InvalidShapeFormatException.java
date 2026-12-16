package exceptions;

public class InvalidShapeFormatException extends Exception {
    private final int lineNumber;

    public InvalidShapeFormatException(int lineNumber, String reason) {
        super("Ошибка в строке " + lineNumber + ": " + reason);
        this.lineNumber = lineNumber;
    }

    public InvalidShapeFormatException(int lineNumber, String reason, Throwable cause) {
        super("Ошибка в строке " + lineNumber + ": " + reason, cause);
        this.lineNumber = lineNumber;
    }

    public int getLineNumber() {
        return lineNumber;
    }
}
