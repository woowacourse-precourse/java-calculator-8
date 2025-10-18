package calculator;

public class StringCalculator {

    public static int calculate(String input) {

        if (input == null) {
            throw new IllegalArgumentException("입력값이 null 입니다.");
        }
        if (input.isEmpty()) {
            return 0;
        }
        String splitRegex = ",|:";
        String numbersPart = input;

        if (numbersPart.startsWith("//")) {
            int newlineIndex = numbersPart.indexOf("\n");
            if (newlineIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다. 예: //;\\n1;2");
            }
            String custom = numbersPart.substring(2, newlineIndex);
            if (custom.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
            }
            String escapedCustom = escapeForRegex(custom);
            splitRegex = splitRegex + "|" + escapedCustom;
            numbersPart = numbersPart.substring(newlineIndex + 1);
        }

        String[] tokens = numbersPart.split(splitRegex, -1);

        int sum = 0;
        for (String token : tokens) {
            if (token == null || token.trim().isEmpty()) {
                throw new IllegalArgumentException("잘못된 입력: 빈 토큰이 존재합니다.");
            }
            String t = token.trim();
            int num;
            try {
                num = Integer.parseInt(t);
            }catch (NumberFormatException e){
                throw new IllegalArgumentException();
            }
            if (num <= 0) {
                throw new IllegalArgumentException("양수만 허용됩니다: " + num);
            }
            sum += num;
        }
        return sum;
    }

    private static String escapeForRegex(String s) {
        StringBuilder sb = new StringBuilder();
        String regexSpecials = "\\.^$|?*+()[]{}";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\\') {
                sb.append("\\\\");
            } else if (regexSpecials.indexOf(c) != -1) {
                sb.append('\\').append(c);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}