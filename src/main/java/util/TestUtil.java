package util;

public class TestUtil {

    public static String formatProperCase(String inputValue) {

        if (inputValue == null || inputValue.trim().isEmpty()) {
            throw new IllegalArgumentException("Input value cannot be null or empty");
        }

        inputValue = inputValue.trim();

        return inputValue.substring(0, 1).toUpperCase() +
                inputValue.substring(1).toLowerCase();
    }
}
