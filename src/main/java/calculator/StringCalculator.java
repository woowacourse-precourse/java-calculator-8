package calculator;

public class StringCalculator {
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";

    public int add(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        return getSum(text);
    }

    private int getSum(String text) {
        int sum = 0;
        for (String num : getSplit(text)) {
            sum += Integer.parseInt(num);
        }
        return sum;
    }

    private String[] getSplit(String text) {
        if (text.contains(CUSTOM_DELIMITER_PREFIX)) {
            String numberString = text.substring(
                    text.indexOf(CUSTOM_DELIMITER_SUFFIX) + CUSTOM_DELIMITER_SUFFIX.length());
            return numberString.split(getCustomDelimiter(text));
        }

        return text.split("[,:]");
    }

    private String getCustomDelimiter(String text) {
        int prefixIdx = text.indexOf(CUSTOM_DELIMITER_PREFIX) + CUSTOM_DELIMITER_PREFIX.length();
        int suffixIdx = text.indexOf(CUSTOM_DELIMITER_SUFFIX);
        return text.substring(prefixIdx, suffixIdx);
    }
}
