package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static boolean isSeparatorIncluded(String str) {
        String substring = str.substring(0, 5);
        return substring.startsWith("//") && substring.endsWith("\\n");
    }

    public static void main(String[] args) {

        boolean isCustomSeparatorIncluded = false;
        int sum = 0;
        char customSeparator = ' ';
        StringBuilder prevSubstr = new StringBuilder();
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        try {
            String numStr = Console.readLine();
            if (numStr.length() > 4 && isSeparatorIncluded(numStr)) {
                customSeparator = numStr.charAt(2);
                isCustomSeparatorIncluded = true;
                numStr = numStr.substring(5);
            }

            for (int i = 0; i < numStr.length(); i++) {
                if (numStr.charAt(i) == ',' || numStr.charAt(i) == ':' ||
                        (isCustomSeparatorIncluded && numStr.charAt(i) == customSeparator)) {
                    sum += Integer.parseInt(prevSubstr.toString());
                    prevSubstr.setLength(0);
                } else if (Integer.parseInt(String.valueOf(numStr.charAt(i))) > 0) {
                    prevSubstr.append(numStr.charAt(i));
                } else
                    throw new IllegalArgumentException();
            }
            if (!prevSubstr.isEmpty())
                sum += Integer.parseInt(prevSubstr.toString());
            System.out.println("결과 : " + sum);
        } catch (Exception e) {
            throw new IllegalArgumentException();
        }
    }
}
