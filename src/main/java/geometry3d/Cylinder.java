package geometry3d;

import exceptions.InvalidFigureParameterException;
import geometry2d.Figure;
import java.util.Locale;

public class Cylinder {
    private final Figure base;
    private final double height;

    public Cylinder(Figure base, double height) {
        if (base == null) {
            throw new InvalidFigureParameterException("base", "основание не должно быть null");
        }
        if (Double.isNaN(height) || Double.isInfinite(height)) {
            throw new InvalidFigureParameterException("height", "высота должна быть конечным числом");
        }
        if (height <= 0) {
            throw new InvalidFigureParameterException("height", "высота должна быть больше нуля");
        }
        this.base = base;
        this.height = height;
    }

    public Figure getBase() {
        return base;
    }

    public double getHeight() {
        return height;
    }

    public double volume() {
        return base.area() * height;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Cylinder(base=%s, height=%.4f)", base, height);
    }
}
