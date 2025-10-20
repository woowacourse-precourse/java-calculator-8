package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;

public class Application {

    public static void main(String[] args) {
        String rawInput = Console.readLine();
        String tempString = "";
        ArrayList<String> numberStrings = new ArrayList<String>();
        for (int i = 0; i < rawInput.length(); i++) {
            char currentCharacter = rawInput.charAt(i);
            if (currentCharacter == ',' || currentCharacter == ':') {
                numberStrings.add(tempString);
                tempString = "";
            } else {
                tempString += currentCharacter;
            }
        }
        numberStrings.add(tempString);

        int total = 0;
        for (String numberString : numberStrings) {
            total += Integer.parseInt(numberString);
        }

//        System.out.println(rawInput);
        System.out.println("결과 : " + total);
    }
}
