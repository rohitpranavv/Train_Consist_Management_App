class CargoSafetyException extends Exception {
    public CargoSafetyException(String message) {
        super(message);
    }
}

public class TrainConsistManagementApp {
    static class ValidationResult {
        private final String statusMessage;
        private final String completionMessage;

        ValidationResult(String statusMessage, String completionMessage) {
            this.statusMessage = statusMessage;
            this.completionMessage = completionMessage;
        }

        public String getStatusMessage() {
            return statusMessage;
        }

        public String getCompletionMessage() {
            return completionMessage;
        }
    }

    static ValidationResult validateAndAssignOutcome(String bogieShape, String cargoType) {
        try {
            if (bogieShape.equalsIgnoreCase("Rectangular") && cargoType.equalsIgnoreCase("Petroleum")) {
                throw new CargoSafetyException("Unsafe cargo assignment!");
            }
            return new ValidationResult(
                    "Cargo assigned successfully -> " + cargoType,
                    "Cargo validation completed for " + bogieShape + " bogie"
            );
        } catch (CargoSafetyException e) {
            return new ValidationResult(
                    "Error: " + e.getMessage(),
                    "Cargo validation completed for " + bogieShape + " bogie"
            );
        }
    }

    public static void validateAndAssign(String bogieShape, String cargoType) {
        ValidationResult result = validateAndAssignOutcome(bogieShape, cargoType);
        System.out.println(result.getStatusMessage());
        System.out.println(result.getCompletionMessage());
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("UC15 - Safe Cargo Assignment");
        System.out.println("==========================================");
        System.out.println();

        // Test Case 1: Safe Assignment
        validateAndAssign("Cylindrical", "Petroleum");
        System.out.println();

        // Test Case 2: Unsafe Assignment
        validateAndAssign("Rectangular", "Petroleum");
        System.out.println();

        System.out.println("UC15 runtime handling completed...");
    }
}
