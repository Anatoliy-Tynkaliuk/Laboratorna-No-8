package ua.io;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import ua.exceptions.DataSerializationException;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.logging.Logger;

public class SerializerService {

    private static final Logger logger = Logger.getLogger(SerializerService.class.getName());

    private static final ObjectMapper jsonMapper = new ObjectMapper();
    private static final ObjectMapper yamlMapper = new ObjectMapper(new YAMLFactory());

    public static <T> void saveToJson(String path, List<T> data) {
        try {
            jsonMapper.writerWithDefaultPrettyPrinter().writeValue(new File(path), data);
            logger.info("JSON успішно збережено у файл: " + path);
        } catch (IOException e) {
            logger.severe("Помилка збереження JSON: " + e.getMessage());
            throw new DataSerializationException("JSON save failed", e);
        }
    }

    public static <T> List<T> loadFromJson(String path, Class<T> clazz) {
        try {
            return jsonMapper.readValue(
                    new File(path),
                    jsonMapper.getTypeFactory().constructCollectionType(List.class, clazz)
            );
        } catch (IOException e) {
            logger.severe("Помилка читання JSON: " + e.getMessage());
            throw new DataSerializationException("JSON load failed", e);
        }
    }

    public static <T> void saveToYaml(String path, List<T> data) {
        try {
            yamlMapper.writerWithDefaultPrettyPrinter().writeValue(new File(path), data);
            logger.info("YAML успішно збережено у файл: " + path);
        } catch (IOException e) {
            logger.severe("Помилка збереження YAML: " + e.getMessage());
            throw new DataSerializationException("YAML save failed", e);
        }
    }

    public static <T> List<T> loadFromYaml(String path, Class<T> clazz) {
        try {
            return yamlMapper.readValue(
                    new File(path),
                    yamlMapper.getTypeFactory().constructCollectionType(List.class, clazz)
            );
        } catch (IOException e) {
            logger.severe("Помилка читання YAML: " + e.getMessage());
            throw new DataSerializationException("YAML load failed", e);
        }
    }
}
