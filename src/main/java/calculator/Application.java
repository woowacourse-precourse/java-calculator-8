package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요");
        String input = Console.readLine(); //되기는 하네

        try {
            int result = CaC(input);
            System.out.println("결과 : " + result);

        } catch (IllegalArgumentException e) {
            System.err.println("오류가 발생했습니다: " + e.getMessage());
        }
    }

    public static int CaC(String input) { //Comma and Colons Detect Func

        if (input == null || input.isBlank()){
            return 0;
        }

        String[] numString = input.split(",|:");;

        int sum = 0;
        for (String token : numString) {
            try{
                int number = Integer.parseInt(token.trim());

                if (number < 0 ) {
                    throw new IllegalArgumentException("음수는 입력이 안됩니다.");
                }

                sum += number;
            } catch (NumberFormatException e){
                throw new IllegalArgumentException("입력 문자열에 숫자가 아닌 값이 포함되어 있습니다.");
            }
        }
        return sum;
    }
}
