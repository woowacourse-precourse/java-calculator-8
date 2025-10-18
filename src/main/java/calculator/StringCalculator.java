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

            String custom = numbersPart.substring(2, newlineIndex);

            String escapedCustom = escapeForRegex(custom);
            splitRegex = splitRegex + "|" + escapedCustom;
            numbersPart = numbersPart.substring(newlineIndex + 1);
        }

        String[] tokens = numbersPart.split(splitRegex, -1);

        int sum = 0;
        for (String token : tokens) {

            String t = token.trim();
            int num;
            num = Integer.parseInt(t);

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