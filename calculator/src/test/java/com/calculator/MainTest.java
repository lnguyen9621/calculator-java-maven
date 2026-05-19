package com.calculator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Main Menu CLI Integration Tests")
class MainTest {

    // Keep track of original system streams so we can restore them later
    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    
    private ByteArrayOutputStream testOut;

    @BeforeEach
    void setUpStreams() {
        // Intercept System.out to capture console outputs for assertions
        testOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(testOut));
    }

    @AfterEach
    void restoreStreams() {
        // Restore standard system inputs and outputs after every test execution
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    /**
     * Helper method to simulate human typing sequences into the terminal
     */
    private void simulateUserInput(String data) {
        ByteArrayInputStream testIn = new ByteArrayInputStream(data.getBytes());
        System.setIn(testIn);
    }

    @Test
    @DisplayName("Menu: Option 5 should exit the application cleanly")
    void testMainMenu_Option5_ExitsCleanly() {
        // Arrange: Simulate typing '5' and hitting enter
        simulateUserInput("5\n");

        // Act: Start the program execution
        Main.main(new String[]{});

        // Assert: Read console log outputs
        String output = testOut.toString();
        assertTrue(output.contains("Thank you for using the Calculator App. Goodbye!"));
    }

    @Test
    @DisplayName("CLI Addition: Happy Path Pipeline Integration")
    void testMainMenu_Option1_PerformsAdditionAndExits() {
        // Arrange: Type '1' (Add), '12' (first num), '13' (second num), then '5' (Exit)
        String simulatedInputs = "1\n12\n13\n5\n";
        simulateUserInput(simulatedInputs);

        // Act
        Main.main(new String[]{});

        // Assert
        String output = testOut.toString();
        assertTrue(output.contains("Result -> 12 + 13 = 25"), 
                "The CLI app failed to successfully process the addition pipeline.");
    }

    @Test
    @DisplayName("CLI Division: Zero Boundary Graceful Handling Check")
    void testMainMenu_Option4_HandlesDivisionByZeroGracefully() {
        // Arrange: Type '4' (Divide), '10' (dividend), '0' (divisor), then '5' (Exit)
        String simulatedInputs = "4\n10\n0\n5\n";
        simulateUserInput(simulatedInputs);

        // Act
        Main.main(new String[]{});

        // Assert
        String output = testOut.toString();
        // Verify that the system intercepted the runtime exception error message smoothly
        assertTrue(output.contains("Error: Division by zero is undefined."));
    }

    @Test
    @DisplayName("CLI Input Mismatch: Recovers from invalid non-numeric inputs")
    void testMainMenu_InvalidInput_ShowsErrorMessageAndContinues() {
        // Arrange: Type 'abc' (invalid), then '5' (Exit)
        String simulatedInputs = "abc\n5\n";
        simulateUserInput(simulatedInputs);

        // Act
        Main.main(new String[]{});

        // Assert
        String output = testOut.toString();
        assertTrue(output.contains("Error: Invalid entry. Please enter a valid number."));
    }
}
