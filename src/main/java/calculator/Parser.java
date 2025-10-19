package calculator;

import java.util.Vector;
import java.util.regex.Pattern;

public class Parser {

    public static String[] stringSplit(String calcString) {
        //System.out.println("Disassembling ...");
        //System.out.println(calcString);
        String[] delimiter = Delimiter.getDelimiter();
        StringBuilder regex = new StringBuilder("(");
        for (String d : delimiter) {
            regex.append(Pattern.quote(d));
            regex.append("|");
        }

        regex.deleteCharAt(regex.lastIndexOf("|"));
        regex.append(")");

        return calcString.split(regex.toString());
    }

    public static Double[] stringToNum(String[] string) {
        Vector<Double> num = new Vector<>();

        for (String s : string) {
            try {
                Double n = Double.parseDouble(s);
                if (n <= 0) {
                    throw new NumberFormatException("num is negative");
                }
                num.add(n);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }

        return num.toArray(new Double[0]);
    }
}
