package geometry2d;

import exceptions.InvalidFigureParameterException;
import java.io.Serial;
import java.util.Locale;

public class Rectangle implements Figure {
    @Serial
    private static final long serialVersionUID = 1L;

    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        validatePositiveFinite("width", width);
        validatePositiveFinite("height", height);
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Rectangle(width=%.4f, height=%.4f)", width, height);
    }

    private static void validatePositiveFinite(String name, double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new InvalidFigureParameterException(name, "значение должно быть конечным числом");
        }
        if (value <= 0) {
            throw new InvalidFigureParameterException(name, "значение должно быть больше нуля");
        }
    }
}
