package calculator;


import static camp.nextstep.edu.missionutils.Console.readLine;


public class Application {
    public static void main(String[] args) {

        //2.1 입력 문구 출력 및 입력 받기
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = readLine();


        //2.2.1 기본 구분자만 입력한 경우
        String delimiterPattern = ",|:";
        String[] numberStrings = input.split(delimiterPattern);

        // 2.3 결과 반환
        int sum = 0;
        for(String number : numberStrings){
            sum += Integer.parseInt(number);
        }

        System.out.print("결과 : ");
        System.out.println(sum);

    }
}
