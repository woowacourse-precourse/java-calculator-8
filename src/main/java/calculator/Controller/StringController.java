package calculator.Controller;

import camp.nextstep.edu.missionutils.Console;

public class StringController {
    public static String Input() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        return Console.readLine();
    }

    public static boolean StringCheck_ContainCustomSeparator(String str) {
        return str.startsWith("//") &&  str.endsWith("\\n");
    }

    public static String AddCustomSeparator(String str) {
        int index = str.indexOf("n");
        return str.substring(2, index - 1);
    }

    public static boolean StringCheck_isDefaultSeparator(String str) {
        return str.equals(",") || str.equals(":");
    }

    public static String[] SplitString(String str, String sep) {
        int index = str.indexOf("n");
        str = str.substring(index + 1);

        return str.split("[," + sep + ":]");
    }

    public static int getTotal(String[] splitstr) {
        int total = 0;
        for (String s : splitstr) {
            int realNumber = Integer.parseInt(s);
            total += realNumber;
        }
        return total;
    }

    public static boolean StringCheck_isNotNumber(String[] splitstr) {
        for (String s : splitstr) {
            try {
                Integer.parseInt(s);
            }
            catch (NumberFormatException e) {
                return true;
            }
        }
        return false;
    }

    public static boolean IntegerCheck_isNegativeNumber(Integer[] numberarray) {
        for (Integer n : numberarray) {
            if (n < 0) {
                return true;
            }
        }
        return false;
    }
}
