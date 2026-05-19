package com.calculator;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Application Comprehensive Test Suite")
class CalculatorTest {

    private Calculator calculator;

    // --- Lifecycle Methods ---

    @BeforeAll
    static void initAll() {
        System.out.println("--- Starting Test Execution Cycle ---");
    }

    @BeforeEach
    void setUp() {
        // Arrange: Instantiate a fresh object context before every individual test execution
        calculator = new Calculator();
        System.out.println("Instantiated fresh Calculator instance for isolated test sequence.");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Test case processing completed. Tearing down context execution.");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("--- All Test Execution Sequences Complete ---");
    }

    // --- Test Suites ---

    @Nested
    @DisplayName("Basic Arithmetic Operation Tests")
    class ArithmeticTests {

        @Test
        @DisplayName("Addition: Happy Path Verification")
        void testAdd_WithStandardIntegers_ReturnsCorrectSum() {
            // Act
            int result = calculator.add(10, 5);
            
            // Assert
            assertEquals(15, result, "The addition method failed to compute the correct mathematical sum.");
        }

        @Test
        @DisplayName("Addition: Edge Case with Negative Values")
        void testAdd_WithNegativeIntegers_ReturnsCorrectSum() {
            // Act & Assert
            assertEquals(-5, calculator.add(-2, -3), "Addition failed when dealing with complex negative constraints.");
        }

        @Test
        @DisplayName("Subtraction: Standard Constraints")
        void testSubtract_WithValidInputs_ReturnsCorrectDifference() {
            // Act
            int result = calculator.subtract(20, 8);
            
            // Assert
            assertEquals(12, result);
        }

        @Test
        @DisplayName("Multiplication: Verification with Zero Identity Properties")
        void testMultiply_WithIdentityBoundaries_ReturnsZeroValue() {
            // Act & Assert
            assertEquals(0, calculator.multiply(50, 0), "Multiplication by zero must produce an explicit zero identity result.");
        }

        @Test
        @DisplayName("Division: Double Precision Accuracy Verification")
        void testDivide_WithValidPrecisionValues_ReturnsAccurateQuotient() {
            // Act
            double result = calculator.divide(10.0, 3.0);
            
            // Assert
            // When asserting floats/doubles, always provide a 3rd parameter (delta allowance) 
            // to guard against standard binary floating-point rounding variations.
            assertEquals(3.3333333333333335, result, 0.000000000000001);
        }
    }

    @Nested
    @DisplayName("Exception and Error Handling Tests")
    class ExceptionTests {

        @Test
        @DisplayName("Division: Exception Throwing on Zero Divisor Entry")
        void testDivide_WithZeroDivisor_ThrowsIllegalArgumentException() {
            // Act & Assert
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
                calculator.divide(5.0, 0.0);
            }, "Expected divide() to throw IllegalArgumentException, but it completed without failure.");

            // Deep Validation: Verify the error messaging contents returned upstream match exact rules
            assertEquals("Division by zero is undefined.", exception.getMessage());
        }

        @Test
        @DisplayName("Square Root: Exception Throwing on Negative Value Entry")
        void testSquareRoot_WithNegativeInput_ThrowsIllegalArgumentException() {
            // Act & Assert
            assertThrows(IllegalArgumentException.class, () -> {
                calculator.squareRoot(-1.0);
            });
        }

        @Test
        @DisplayName("Square Root: Happy Path Validation")
        void testSquareRoot_WithValidPositiveInput_ReturnsCorrectSquareRoot() {
            // Act
            double result = calculator.squareRoot(16.0);
            
            // Assert
            assertEquals(4.0, result, 0.0001);
        }
    }

    @Nested
    @DisplayName("Stateful Memory Allocation Tracking Tests")
    class MemoryTrackingTests {

        @Test
        @DisplayName("Memory: Initial State Constraints should begin at Zero")
        void testGetMemory_InitialState_ReturnsZero() {
            // Assert
            assertEquals(0.0, calculator.getMemory());
        }

        @Test
        @DisplayName("Memory: State Pipeline Mutations should reliably alter global values")
        void testMemoryPipeline_SaveClearCycle_AltersStateAccurately() {
            // Step 1: Mutate system storage configuration
            calculator.saveToMemory(88.5);
            assertEquals(88.5, calculator.getMemory(), "State context did not capture the target reference double input.");

            // Step 2: Test state isolation reset capability
            calculator.clearMemory();
            assertEquals(0.0, calculator.getMemory(), "Memory state failed to purge parameters back to default initialized layouts.");
        }
    }
}