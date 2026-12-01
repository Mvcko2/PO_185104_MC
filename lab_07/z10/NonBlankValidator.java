package z10;

public class NonBlankValidator extends Validator {

    @Override
    public boolean isValid(String text) {
        return text != null && !text.isBlank();
    }
}