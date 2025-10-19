package calculator;

import config.InputValidator;

public class CustomDelimiterParser {

    public String[] parse(String input) {
        InputValidator.validateRawInput(input);
        if (input.isEmpty()) return new String[0];

        if (input.startsWith("//")) {
            int nl = input.indexOf('\n');
            int nlLen = 1;
            if (nl < 0) {              
                nl = input.indexOf("\\n");
                nlLen = 2;
            }
            if (nl < 0) throw new IllegalArgumentException("\\n이 없습니다.");

            String delimiter = input.substring(2, nl);
            if (delimiter.length() != 1)
                throw new IllegalArgumentException("커스텀 구분자는 1글자여야 합니다.");
            char d = delimiter.charAt(0);

            String numbers = input.substring(nl + nlLen);
            return splitBySingleChar(numbers, d);
        }

        return splitByCommaOrColon(input);
    }

    private String[] splitBySingleChar(String s, char delimiter) {
        int count = 1;
        for (int i = 0; i < s.length(); i++)
            if (s.charAt(i) == delimiter) count++;

        String[] result = new String[count];
        int start = 0, idx = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == delimiter) {
                result[idx++] = s.substring(start, i);
                start = i + 1;
            }
        }
        result[idx] = s.substring(start);
        return result;
    }

    private String[] splitByCommaOrColon(String s) {
        int count = 1;
        for (int i = 0; i < s.length(); i++)
            if (s.charAt(i) == ',' || s.charAt(i) == ':') count++;

        String[] result = new String[count];
        int start = 0, idx = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == ',' || ch == ':') {
                result[idx++] = s.substring(start, i);
                start = i + 1;
            }
        }
        result[idx] = s.substring(start);
        return result;
    }
}
