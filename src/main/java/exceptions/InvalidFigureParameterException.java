package exceptions;

public class InvalidFigureParameterException extends RuntimeException {
    private final String parameterName;

    public InvalidFigureParameterException(String parameterName, String reason) {
        super("Некорректный параметр '" + parameterName + "': " + reason);
        this.parameterName = parameterName;
    }

    public String getParameterName() {
        return parameterName;
    }
}
