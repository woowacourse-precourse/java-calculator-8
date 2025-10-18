package calculator;


import java.util.Arrays;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    // 커스텀 구분자 존재하는지 확인
    public static boolean check(String str){
        return str.contains("//") && str.contains("\\n");
    }
    // 결과 출력
    public static void printResult(String str){
        String custom = ""; // custom 구분자
        String[] num = {};
        if(check(str)){
            custom = str.charAt(str.indexOf("//") + 2) + ""; // 커스텀 구분자
            str = str.replace("//", "");
            str = str.replace("\\n", "");
            num = str.split(custom);
        }
        else{
            num = str.split("[,;]");
        }

        System.out.println(Arrays.toString(num));
    }
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String str = readLine();
        printResult(str);

    }
}
