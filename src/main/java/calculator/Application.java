package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String inputStr = readLine();
        String[] splittedStrings = separateStr(inputStr);

        int result = add(splittedStrings);
        System.out.println("결과 : " + result);
    }

    //문자열 기준으로 숫자가 들어있는 배열을 생성한다.
    private static String[] separateStr(String inputStr) {
        //구분자를 기준으로 숫자들을 나누어 배열로 만든다.
        return inputStr.split("[,:]");
    }

    //배열에 있는 문자들을 숫자로 바꾸고 숫자들의 합을 구한다.
    private static int add(String[] splittedStrings) {
        int sum = 0;
        for (String s : splittedStrings) {
            int number = Integer.parseInt(s);
            sum += number;
        }
        return sum;
    }
}
