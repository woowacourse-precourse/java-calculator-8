package calculator.model;

import java.util.regex.Pattern;

public class StringAddCalculator {

    private static final String DEFAULT_DELIMS_REGEX = "[,:]";

    public int calculate(String input) {
        if (input == null) {
            throw error("error", "입력은 null일 수 없습니다.");
        }

        String normalized = input.replace("\\n", "\n");

        if ("\n".equals(normalized) || normalized.isEmpty()) {
            return 0;
        }

        boolean customMode = false;
        String body = normalized;
        String delimRegex = DEFAULT_DELIMS_REGEX;

        if (normalized.startsWith("//")) {
            int nl = normalized.indexOf('\n');
            if (nl < 0) {
                throw error("error2", "커스텀 구분자 형식이 한쌍이 아닙니다(\\n 누락).");
            }
            String header = normalized.substring(2, nl);
            if (header.length() != 1 || header.charAt(0) == ' ') {
                throw error("error3", "커스텀 구분자는 공백이 아니며 길이 1이어야 합니다.");
            }
            customMode = true;
            char custom = header.charAt(0);
            delimRegex = Pattern.quote(String.valueOf(custom)) + "|" + DEFAULT_DELIMS_REGEX;
            body = normalized.substring(nl + 1);
        }

        checkSum(body, customMode);

        String[] tokens = splitNum(body, delimRegex);

        return sumNum(tokens);
    }

    public String[] splitNum(String body, String delimRegex) {
        return body.split(delimRegex, -1);
    }

    public void checkSum(String body, boolean customMode) {
        if (body.chars().anyMatch(ch -> ch == ' ' || ch == '\t')) {
            throw error("error1", "문자열 중간에 공백이 포함되었습니다.");
        }

        if (!customMode) {
            if (Pattern.compile("[^0-9A-Za-z,:\\-]").matcher(body).find()) {
                throw error("error1", "허용되지 않은 문자가 포함되었습니다.");
            }
        }
    }

    public int sumNum(String[] tokens) {
        long sum = 0;
        for (String t : tokens) {
            if (t.isEmpty()) {
                continue;
            }

            if (Pattern.compile("[A-Za-z]").matcher(t).find()) {
                throw error("error4", "숫자 토큰에 문자가 섞였습니다.");
            }

            if (t.startsWith("-")) {
                if (t.matches("-\\d+")) {
                    throw error("error6", "음수는 허용되지 않습니다.");
                } else {
                    throw error("error6", "음수 혹은 잘못된 숫자 형식입니다.");
                }
            }

            if (!t.matches("\\d+")) {
                throw error("error1", "잘못된 토큰 형식입니다.");
            }

            sum += Integer.parseInt(t);
        }
        return (int) sum;
    }

    public String outputData(int result) {
        return "결과 : " + result;
    }

    public IllegalArgumentException error(String code, String message) {
        return new IllegalArgumentException(code + ": " + message);
    }
}