package geometry2d;

import exceptions.InvalidFigureParameterException;
import java.io.Serial;
import java.util.Locale;

public class Circle implements Figure {
    @Serial
    private static final long serialVersionUID = 1L;

    private final double radius;

    public Circle(double radius) {
        validatePositiveFinite("radius", radius);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Circle(radius=%.4f)", radius);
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
