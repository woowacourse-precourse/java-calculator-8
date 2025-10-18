package calculator;

import calculator.obj.CalculationSupporter;
import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        CalculationSupporter supporter = new CalculationSupporter();
        int sum = 0;
        StringBuilder prevSubstr = new StringBuilder();

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String numStr = Console.readLine();
        if (supporter.isSeparatorIncluded(numStr)) {
            char customSeparator = numStr.charAt(2);
            supporter.addCustomSeparator(customSeparator);
            numStr = numStr.substring(5);
        }

        for (int i = 0; i < numStr.length(); i++) {
            if (supporter.isSeparator(prevSubstr.toString(), numStr.charAt(i))) {
                sum += Integer.parseInt(prevSubstr.toString());
                prevSubstr.setLength(0);
            } else {
                // 2자리 이상인 수를 입력받는 경우도 고려
                prevSubstr.append(numStr.charAt(i));
            }
        }
        if (!prevSubstr.isEmpty())
            sum += Integer.parseInt(prevSubstr.toString());
        System.out.println("결과 : " + sum);
    }
}

