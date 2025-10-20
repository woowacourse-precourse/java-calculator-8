package calculator;

import camp.nextstep.edu.missionutils.Console;


public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String input = Console.readLine();


        Application app = new Application();
        String result = app.calculate(input);

        System.out.println("결과: " + result);

    }
        String calculate (String input) {

            if (input == null || input.isEmpty()) {
                return "0";
            }


            String delimiter = ",|:";


            String[] numbers = input.split(delimiter);


            int sum = 0;
            for (String number : numbers) {
                sum += Integer.parseInt(number);
            }
            return ""+sum;

        }
}

