package storage;

import exceptions.InvalidFigureParameterException;
import exceptions.InvalidShapeFormatException;
import geometry2d.Circle;
import geometry2d.Figure;
import geometry2d.Rectangle;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TextFigureStorage implements FigureStorage {

    @Override
    public List<Figure> read(Path path) throws IOException, InvalidShapeFormatException {
        List<Figure> result = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                result.add(parseLine(trimmed, lineNumber));
            }
        }
        return result;
    }

    @Override
    public void write(Path path, List<Figure> figures) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (Figure figure : figures) {
                if (figure instanceof Circle circle) {
                    writer.write(String.format(Locale.US, "CIRCLE;%s", circle.getRadius()));
                    writer.newLine();
                } else if (figure instanceof Rectangle rectangle) {
                    writer.write(String.format(Locale.US, "RECTANGLE;%s;%s",
                            rectangle.getWidth(), rectangle.getHeight()));
                    writer.newLine();
                } else {
                    throw new IOException("Неподдерживаемый тип фигуры при записи: " + figure.getClass().getName());
                }
            }
        }
    }

    private Figure parseLine(String line, int lineNumber) throws InvalidShapeFormatException {
        String[] parts = line.split(";");
        String type = parts[0].trim().toUpperCase(Locale.ROOT);

        try {
            return switch (type) {
                case "CIRCLE" -> {
                    if (parts.length != 2) {
                        throw new InvalidShapeFormatException(
                                lineNumber, "для CIRCLE ожидается 1 параметр (радиус)");
                    }
                    double radius = Double.parseDouble(parts[1].trim());
                    yield new Circle(radius);
                }
                case "RECTANGLE" -> {
                    if (parts.length != 3) {
                        throw new InvalidShapeFormatException(
                                lineNumber, "для RECTANGLE ожидается 2 параметра (ширина и высота)");
                    }
                    double width = Double.parseDouble(parts[1].trim());
                    double height = Double.parseDouble(parts[2].trim());
                    yield new Rectangle(width, height);
                }
                default -> throw new InvalidShapeFormatException(
                        lineNumber, "неизвестный тип фигуры: " + parts[0].trim());
            };
        } catch (NumberFormatException e) {
            throw new InvalidShapeFormatException(lineNumber, "ошибка преобразования числа", e);
        } catch (InvalidFigureParameterException e) {
            throw new InvalidShapeFormatException(lineNumber, e.getMessage(), e);
        }
    }
}
