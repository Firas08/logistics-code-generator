package com.logistics.codegenerator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for the {@link CodeGeneratorService}.
 * This class validates the core functionality of the code generation logic,
 * ensuring that codes are generated according to specified rules and are unique.
 */
public class CodeGeneratorServiceTest {

    /**
     * Tests that a code generated for the "HEAVY" rule starts with the expected prefix "H01".
     */
    @Test
    public void shouldGenerateHeavyCode() {
        // Arrange: Initializes a new instance of the service under test.
        CodeGeneratorService service = new CodeGeneratorService();

        // Act: Asks the service to generate a "HEAVY" code.
        String result = service.generateCode("HEAVY");

        // Assert: Checks if the generated code starts with the expected prefix.
        assertTrue(result.startsWith("H01"));
    }

    /**
     * Tests that a code generated for the "EXPRESS" rule starts with the expected prefix "E01".
     */
    @Test
    public void shouldGenerateExpressCode() {
        // Arrange: Initializes a new instance of the service under test.
        CodeGeneratorService service = new CodeGeneratorService();

        // Act: Asks the service to generate an "EXPRESS" code.
        String result = service.generateCode("EXPRESS");

        // Assert: Checks if the generated code starts with the expected prefix.
        assertTrue(result.startsWith("E01"));
    }

    /**
     * Tests that two codes generated with the same rule are not identical, ensuring a unique suffix.
     */
    @Test
    public void shouldGenerateCodeWithUniquesuffix() {
        // Arrange: Initializes a new instance of the service under test.
        CodeGeneratorService service = new CodeGeneratorService();

        // Act: Generates two "HEAVY" codes.
        String code1 = service.generateCode("HEAVY");
        String code2 = service.generateCode("HEAVY");

        // Assert: Checks that both codes start with the correct prefix, but are not identical.
        assertTrue(code1.startsWith("H01"));
        assertTrue(code2.startsWith("H01"));
        assertNotEquals(code1, code2);
    }
}