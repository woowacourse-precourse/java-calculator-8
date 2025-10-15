package calculator;

import calculator.userInterface.Interface;
import java.util.Arrays;

public class Application {

    private static int sum = 0;

    public static void main(String[] args) {

        String input = Interface.input();
        String numbersAndDelimeters = input;

        //각 위치를 잘라내자.
        int slashNIndex = input.indexOf("\\n");
        if (slashNIndex != -1) {
            slashNIndex += 2;
            String customeDelimeterInfoString = input.substring(0, slashNIndex);
            customeDelimeterInfoString = customeDelimeterInfoString.replace("\\n", "");
            customeDelimeterInfoString = customeDelimeterInfoString.replace("//", "");

            numbersAndDelimeters = numbersAndDelimeters.substring(slashNIndex);

            Arrays.stream(numbersAndDelimeters.split("[,:" + customeDelimeterInfoString + "]"))
                    .forEach(Application::isNumber);
        } else {
            Arrays.stream(numbersAndDelimeters.split("[,:]"))
                    .forEach(Application::isNumber);
        }

        Interface.output(sum);
    }

    private static void isNumber(String s) {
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
