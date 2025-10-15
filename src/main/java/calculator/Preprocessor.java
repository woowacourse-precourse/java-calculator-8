package calculator;

public class Preprocessor {
    public static class PreprocessResult {
        public String numberPart;
        public char customDelimiter;
        public boolean hasCustomDelimiter;

        public PreprocessResult(String numberPart, char customDelimiter, boolean hasCustomDelimiter) {
            this.numberPart = numberPart;
            this.customDelimiter = customDelimiter;
            this.hasCustomDelimiter = hasCustomDelimiter;
        }
    }

    public PreprocessResult preprocess(String inputString) {
        if (inputString.isEmpty()) {
            return new PreprocessResult("", '\0', false);
        }

        if (inputString.startsWith("//")) {
            char customDelimiter = inputString.charAt(2);
            int newlineIndex = inputString.indexOf("\\n");

            if (newlineIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
            }

            String numberPart = inputString.substring(newlineIndex + 2);
            return new PreprocessResult(numberPart, customDelimiter, true);
        } else {
            return new PreprocessResult(inputString, '\0', false);
        }
    }
}