package z4;

public class PasswordValidator {

    private class ValidationResult {

        private boolean valid;
        private String message;

        private ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
    }
}