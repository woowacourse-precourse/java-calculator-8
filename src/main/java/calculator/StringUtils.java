package calculator;

public class StringUtils {

    public static String reverse(String numberStr) {

        StringBuilder sumBuilder = new StringBuilder(numberStr);
        sumBuilder.reverse();
        return sumBuilder.toString();
    }

    public static String[] sortByLengthAsc(String numberStr1, String numberStr2) {

        String[] ordered = new String[]{numberStr1, numberStr2};

        if (numberStr2.length() < numberStr1.length()) {
            ordered[0] = numberStr2;
            ordered[1] = numberStr1;
        }

        return ordered;
    }
}
