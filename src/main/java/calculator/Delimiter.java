package calculator;

import java.util.Vector;

public class Delimiter {
    private static String inputString;
    private static String calcString;
    private static Vector<String> delimiter = new Vector<>();

    private static void identifyDelimiter(String s) {
        //System.out.println(s);
        calcString = s;
        if (s.length() < 2) {
            return;
        }
        if (s.startsWith("//")) {
            int endI = s.indexOf("\\n");
            String customDelimiter = s.substring(2, endI);

            //System.out.println(customDelimiter);

            if (customDelimiter.equals(".")) {
                throw new IllegalArgumentException(". is not allowed");
            }

            delimiter.add(customDelimiter);

            identifyDelimiter(s.substring(endI + 2));
        }
    }

    public static void setDelimiter(String s) {
        inputString = s;
        delimiter.add(",");
        delimiter.add(":");
        identifyDelimiter(inputString);
    }

    public static String getCalcString() {
        return calcString;
    }

    public static String[] getDelimiter() {
        return delimiter.toArray(new String[0]);
    }
}
