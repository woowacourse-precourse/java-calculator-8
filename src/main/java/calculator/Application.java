package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        //문자열 받기
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str=readLine();
        int result= add(stringSplit(str));
        System.out.println("결과 : "+result);
    }

    public static String[] stringSplit(String string){
        //예외 처리

        if (string.contains("\\n")) {
            string = string.replace("\\n", "\n");
        }
        //기본 구분자로 구분& 커스텀 구분자 추가
        Matcher matcher = Pattern.compile("^//(.)\\r?\\n(.*)$", Pattern.DOTALL).matcher(string);
        if(matcher.matches()){
            //커스텀 구분자
            String delimiter = Pattern.quote(matcher.group(1));
            return matcher.group(2).split(delimiter);
        }
        String std= "[,:]";
        return string.split(std);
    }

    public static int add(String[] list){
        int sum = 0;
        for  (String str : list) {
            int n;
            try {
                n = Integer.parseInt(str);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값: " + str);
            }

            if (n < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + n);
            }
            sum += n;
        }
        return sum;
    }
}
