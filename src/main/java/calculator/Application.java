package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        try {
            String[] inputs = input();
            String separator = inputs[0], inputToAdd = inputs[1];

            verifyInput(separator, inputToAdd);
            int result = 0;
            String regex = "[" + separator + "]";
            String[] nums = inputToAdd.split(regex);
            for (String num : nums) {
                result += Integer.parseInt(num);
            }

            System.out.println("결과 : " + result);
        } catch (Exception e) {
            return;
        }
    }

    static String[] input() throws IllegalArgumentException {
        String separator = ",:";
        String inputToAdd;
        try {
            String inputs = Console.readLine();

            if (inputs.startsWith("//")) {
                String[] subInputs = inputs.split("\\\\n");
                separator += subInputs[0].substring(2); // 커스텀 구분자는 [2]부터 '\n'까지 이므로 substring 사용
                inputToAdd = subInputs[1];
            } else {
                inputToAdd = inputs;
            }
        } catch (Exception e) {
            throw new IllegalArgumentException();
        }

        return new String[]{separator, inputToAdd};
    }

    static void verifyInput(String separator, String inputToAdd) throws IllegalArgumentException {
        if (separator.matches(".*[0-9].*")) { // 구분자에 숫자가 포함되어있으면 예외처리
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < inputToAdd.length(); i++) {
            if (("0123456789" + separator).indexOf(inputToAdd.charAt(i))
                    == -1) { // 계산할 문자열에 숫자와 구분자 외의 문자가 포함되어있으면 예외처리
                throw new IllegalArgumentException();
            }
        }
    }
}