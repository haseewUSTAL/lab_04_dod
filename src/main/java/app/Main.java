package app;

import exceptions.InvalidFigureParameterException;
import exceptions.InvalidShapeFormatException;
import geometry2d.Figure;
import geometry3d.Cylinder;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;
import storage.BinaryFigureStorage;
import storage.FigureStorage;
import storage.TextFigureStorage;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        Path inputTextPath;
        Path outputBinPath;

        if (args.length >= 2) {
            inputTextPath = Path.of(args[0]);
            outputBinPath = Path.of(args[1]);
        } else {
            System.out.print("Введите путь к входному текстовому файлу (например, data/figures.txt): ");
            String inStr = scanner.nextLine().trim();
            System.out.print("Введите путь к выходному бинарному файлу (например, data/figures.bin): ");
            String outStr = scanner.nextLine().trim();
            inputTextPath = Path.of(inStr.isEmpty() ? "data/figures.txt" : inStr);
            outputBinPath = Path.of(outStr.isEmpty() ? "data/figures.bin" : outStr);
        }

        FigureStorage textStorage = new TextFigureStorage();
        FigureStorage binaryStorage = new BinaryFigureStorage();

        List<Figure> figures;
        try {
            figures = textStorage.read(inputTextPath);
        } catch (IOException | InvalidShapeFormatException | ClassNotFoundException e) {
            System.err.println("Ошибка при чтении текстового файла: " + e.getMessage());
            return;
        }

        System.out.println("\n--- Прочитанные фигуры ---");
        for (Figure figure : figures) {
            System.out.printf("%s | area=%.4f | perimeter=%.4f%n",
                    figure, figure.area(), figure.perimeter());
        }

        if (figures.isEmpty()) {
            System.out.println("\nСписок фигур пуст — создание цилиндра пропущено.");
        } else {
            Random random = new Random();
            Figure base = figures.get(random.nextInt(figures.size()));

            System.out.print("\nВведите высоту цилиндра (положительное число, по умолчанию 10.0): ");
            String heightInput = scanner.nextLine().trim();
            double height = heightInput.isEmpty() ? 10.0 : Double.parseDouble(heightInput);

            try {
                Cylinder cylinder = new Cylinder(base, height);
                System.out.printf("Цилиндр создан: основание=%s, высота=%.4f, объём=%.4f%n",
                        cylinder.getBase(), cylinder.getHeight(), cylinder.volume());
            } catch (InvalidFigureParameterException e) {
                System.err.println("Не удалось создать цилиндр: " + e.getMessage());
            }
        }

        try {
            binaryStorage.write(outputBinPath, figures);
            System.out.println("\nСписок фигур успешно сохранён в бинарный файл: " + outputBinPath);
        } catch (IOException e) {
            System.err.println("Ошибка при записи бинарного файла: " + e.getMessage());
        }
    }
}
