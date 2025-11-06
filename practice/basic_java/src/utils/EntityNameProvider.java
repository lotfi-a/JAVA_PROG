package utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import enums.EntityType;

import java.io.InputStream;
import java.util.*;

public class EntityNameProvider {
    private static final Map<String, List<String>> names = new HashMap<>();

    static {
        try (InputStream input = EntityNameProvider.class
                .getResourceAsStream("../ressources/entity_names.json")) {
            ObjectMapper mapper = new ObjectMapper();
            Map<String, List<String>> data = mapper.readValue(
                    input,
                    new TypeReference<>() {}
            );
            names.putAll(data);
        } catch (Exception e) {
            Logger.logError("Failed to load entity names: %s", e.getMessage());
        }
    }

    public static String getRandomName(EntityType entityType) {
        List<String> list = names.get(entityType.name());
        if (list == null || list.isEmpty()) return "Unknown";
        return list.get(new Random().nextInt(list.size()));
    }
}

