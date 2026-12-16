package storage;

import geometry2d.Figure;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class BinaryFigureStorage implements FigureStorage {

    @Override
    public List<Figure> read(Path path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
            Object obj = ois.readObject();
            if (!(obj instanceof List<?> rawList)) {
                throw new IOException("Файл не содержит список объектов (получен тип: "
                        + (obj == null ? "null" : obj.getClass().getName()) + ")");
            }
            List<Figure> figures = new ArrayList<>(rawList.size());
            for (Object item : rawList) {
                if (!(item instanceof Figure figure)) {
                    throw new IOException("Элемент списка не является Figure (получен тип: "
                            + (item == null ? "null" : item.getClass().getName()) + ")");
                }
                figures.add(figure);
            }
            return figures;
        }
    }

    @Override
    public void write(Path path, List<Figure> figures) throws IOException {
        // Копируем в ArrayList, чтобы гарантировать сериализуемость списка
        ArrayList<Figure> serializableList = new ArrayList<>(figures);
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(path))) {
            oos.writeObject(serializableList);
        }
    }
}
