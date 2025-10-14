package calculator.domain;

public enum Delimiter {
    COMMA(","), COLON(":"), CUSTOM_DELIMITER_PREFIX("\\\\"), CUSTOM_DELIMITER_SUFFIX("\\n");
    private final String data;
    private static final int CUSTOM_DELIMITER_PREFIX_SKIP_INDEX = 2;
    Delimiter(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public static String findCustomDelimiter(String data) {
        int prefixIndex = data.indexOf(CUSTOM_DELIMITER_PREFIX.data);
        int suffixIndex = data.lastIndexOf(CUSTOM_DELIMITER_SUFFIX.data);
        return data.substring(prefixIndex + CUSTOM_DELIMITER_PREFIX_SKIP_INDEX, suffixIndex);
    }

    public static boolean isExistsCustomDelimiter(String data) {
        boolean prefixExists = data.startsWith(CUSTOM_DELIMITER_PREFIX.data);
        boolean suffixExists = data.endsWith(CUSTOM_DELIMITER_SUFFIX.data);
        return prefixExists && suffixExists;
    }
}
