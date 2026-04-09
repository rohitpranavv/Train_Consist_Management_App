import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TrainConsistManagementAppTest {
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputStream;

    @Before
    public void setUp() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @After
    public void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    public void validateAndAssignOutcomeReturnsSuccessForSafeCargoAssignment() {
        TrainConsistManagementApp.ValidationResult result =
                TrainConsistManagementApp.validateAndAssignOutcome("Cylindrical", "Petroleum");

        assertEquals("Cargo assigned successfully -> Petroleum", result.getStatusMessage());
        assertEquals("Cargo validation completed for Cylindrical bogie", result.getCompletionMessage());
    }

    @Test
    public void validateAndAssignOutcomeReturnsErrorForUnsafeCargoAssignment() {
        TrainConsistManagementApp.ValidationResult result =
                TrainConsistManagementApp.validateAndAssignOutcome("Rectangular", "Petroleum");

        assertEquals("Error: Unsafe cargo assignment!", result.getStatusMessage());
        assertEquals("Cargo validation completed for Rectangular bogie", result.getCompletionMessage());
    }

    @Test
    public void validateAndAssignPrintsExpectedMessages() {
        TrainConsistManagementApp.validateAndAssign("Rectangular", "Petroleum");

        String output = outputStream.toString();
        assertTrue(output.contains("Error: Unsafe cargo assignment!"));
        assertTrue(output.contains("Cargo validation completed for Rectangular bogie"));
    }

    @Test
    public void mainPrintsUc15ScenarioSummary() {
        TrainConsistManagementApp.main(new String[0]);

        String output = outputStream.toString();
        assertTrue(output.contains("UC15 - Safe Cargo Assignment"));
        assertTrue(output.contains("Cargo assigned successfully -> Petroleum"));
        assertTrue(output.contains("Error: Unsafe cargo assignment!"));
        assertTrue(output.contains("UC15 runtime handling completed..."));
    }
}
