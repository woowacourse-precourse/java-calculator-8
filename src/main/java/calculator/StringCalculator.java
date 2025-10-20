package calculator;

public class StringCalculator {

    public String add(String sum, String number) {

        String[] orderedByLengthAsc = StringUtils.sortByLengthAsc(sum, number);
        String small = orderedByLengthAsc[0];
        String big = orderedByLengthAsc[1];

        small = StringUtils.reverse(small);
        big = StringUtils.reverse(big);

        return calculate(small, big);
    }

    private String calculate(String small, String big) {

        StringBuilder result = new StringBuilder();
        int carry = 0;

        for (int i = 0; i < small.length(); i++) {

            int b = big.charAt(i) - '0';
            int s = small.charAt(i) - '0';
            int r = b + s + carry;

            carry = 0;

            if (r >= 10) {
                carry++;
                r -= 10;
            }

            result.append(r);
        }

        for (int i = small.length(); i < big.length(); i++) {

            int b = big.charAt(i) - '0';
            int r = b + carry;

            carry = 0;

            if (r >= 10) {
                carry++;
                r -= 10;
            }

            result.append(r);
        }

        if (carry > 0) {
            result.append(carry);
        }

        return result.reverse().toString();
    }

}
