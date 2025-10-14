package calculator.domain;

public enum Delimiter {
    COMMA(","), COLON(":"), CUSTOM_DELIMITER_PREFIX("//"), CUSTOM_DELIMITER_SUFFIX("\\n");
    private final String data;
    private static final int NON_EXISTS_CUSTOM_DELIMITER = -1;
    Delimiter(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public static String extractCustomDelimiter(String data) {
        int prefixIndex = getPrefixIndex(data);
        int suffixIndex = getSuffixIndex(data);
        return data.substring(prefixIndex + CUSTOM_DELIMITER_PREFIX.data.length(), suffixIndex);
    }

    private static int getPrefixIndex(String data) {
        return data.indexOf(CUSTOM_DELIMITER_PREFIX.data);
    }
    private static int getSuffixIndex(String data) {
       return data.lastIndexOf(CUSTOM_DELIMITER_SUFFIX.data);
    }


    public static boolean isExistsCustomDelimiter(String data) {
        int suffixIndex = getSuffixIndex(data);
        if (hasNotCustomDelimiter(suffixIndex)) {
            return false;
        }
        String findSuffix = data.substring(suffixIndex, suffixIndex + CUSTOM_DELIMITER_SUFFIX.data.length());
        boolean prefixExists = data.startsWith(CUSTOM_DELIMITER_PREFIX.data);
        boolean suffixExists = findSuffix.equals(CUSTOM_DELIMITER_SUFFIX.data);
        return prefixExists && suffixExists;
    }
    public static String removeCustomDelimiter(String data) {
        int suffixIndex = getSuffixIndex(data);
        return data.substring(suffixIndex + CUSTOM_DELIMITER_SUFFIX.data.length());
    }
    private static boolean hasNotCustomDelimiter(int suffixIndex) {
        return suffixIndex == NON_EXISTS_CUSTOM_DELIMITER;
    }
}
