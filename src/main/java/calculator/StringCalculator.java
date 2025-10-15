package calculator;

import java.util.Arrays;

public class StringCalculator {

    private static int sum = 0;

    public int calculate(String input) {
        int slashNIndex = input.indexOf("\\n");

        String numbersAndDelimeters = input;

        if (slashNIndex != -1) {
            slashNIndex += 2;
            String customeDelimeterInfoString = input.substring(0, slashNIndex);
            customeDelimeterInfoString = customeDelimeterInfoString.replace("\\n", "");

            numbersAndDelimeters = numbersAndDelimeters.substring(slashNIndex);

            Arrays.stream(numbersAndDelimeters.split("[,:" + customeDelimeterInfoString + "]"))
                    .forEach(this::isNumber);
        } else {
            Arrays.stream(numbersAndDelimeters.split("[,:]"))
                    .forEach(this::isNumber);
        }

        return sum;
    }

    private void isNumber(String s) {
        try {

            int pureNumber = Integer.parseInt(s);
            if (pureNumber < 0) {
                throw new IllegalArgumentException();
            }
            sum += pureNumber;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

}
