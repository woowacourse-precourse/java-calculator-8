package calculator.domain;

public enum Delimiter {
    COMMA(","), COLON(":"), CUSTOM_DELIMITER_PREFIX("\\\\"), CUSTOM_DELIMITER_SUFFIX("\\n");
    private final String data;
    private static final int CUSTOM_DELIMITER_PREFIX_SKIP_INDEX = 2;
    private static final int CUSTOM_DELIMITER_SUFFIX_FIND_INDEX = 2;
    private static final int SUBSTRING_INDEX = 2;
    Delimiter(String data) {
        this.data = data;
    }

    public String getData() {
        return data;
    }

    public static String findCustomDelimiter(String data) {
        int prefixIndex = getPrefixIndex(data);
        int suffixIndex = getSuffixIndex(data);
        return data.substring(prefixIndex + CUSTOM_DELIMITER_PREFIX_SKIP_INDEX, suffixIndex);
    }

    private static int getPrefixIndex(String data) {
        return data.indexOf(CUSTOM_DELIMITER_PREFIX.data);
    }
    private static int getSuffixIndex(String data) {
       return data.lastIndexOf(CUSTOM_DELIMITER_SUFFIX.data);
    }


    public static boolean isExistsCustomDelimiter(String data) {
        int suffixIndex = getSuffixIndex(data);
        if (suffixIndex == -1) {
            return false;
        }
        String findSuffix = data.substring(suffixIndex, suffixIndex + CUSTOM_DELIMITER_SUFFIX_FIND_INDEX);
        boolean prefixExists = data.startsWith(CUSTOM_DELIMITER_PREFIX.data);
        boolean suffixExists = findSuffix.equals(CUSTOM_DELIMITER_SUFFIX.data);
        return prefixExists && suffixExists;
    }
    public static String customDelimiterDeleteToData(String data) {
        int suffixIndex = getSuffixIndex(data);
        return data.substring(suffixIndex + SUBSTRING_INDEX);
    }
}
