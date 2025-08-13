package com.logistics.codegenerator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


/**
 * Service responsible for generating unique, prefixed codes for different logistics types.
 * It uses a Map to store type-prefix associations for easy extension.
 */
@Service
public class CodeGeneratorService {
    private static final Logger LOGGER = LogManager.getLogger(CodeGeneratorService.class);

    // Using a Map to store prefixes allows for easy addition of new code types
    // without changing the core logic of the code generation method.
    private static final Map<String, String> PREFIXES = new HashMap<>();

    // Static initializer block to populate the prefixes map when the class is loaded.
    static {
        PREFIXES.put("HEAVY", "H01");
        PREFIXES.put("Fragile", "F02");
        PREFIXES.put("EXPRESS", "E01");
    }

    /**
     * Generates a unique code for a given logistics type.
     * The code is composed of a predefined prefix and a universally unique identifier (UUID).
     *
     * @param type The type of the code to generate ("HEAVY", "EXPRESS").
     * @return A unique, prefixed code string (e.g., "H01-123e4567-e89b-12d3-a456-426614174000").
     * @throws IllegalArgumentException if the provided type is not supported (not found in the PREFIXES map).
     */
    public String generateCode(String type) {
        // Retrieve the prefix associated with the given 'type' from the map.
        String prefix = PREFIXES.get(type);
        LOGGER.info("Attempting to generate code for type: {}. Found prefix: {}", type, prefix);

        // Validate if a prefix was found for the given type.
        if (prefix == null) {
            LOGGER.error("Unsupported code type provided: {}", type);
            throw new IllegalArgumentException("No such type: " + type);
        }

        // Generate a unique suffix using a UUID to ensure the code is unique.
        String uniqueSuffix = UUID.randomUUID().toString();

        // Concatenate the prefix and the unique suffix, separated by a hyphen.
        return prefix + "-" + uniqueSuffix;
    }
}