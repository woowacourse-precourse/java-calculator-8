package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    private static final String REGEX = "^(//.\\\\n)?[0-9]+(.[0-9]+)*$";
    private static final String DEFAULT_REGEX ="^[0-9]+([,:][0-9]+)*$";

    /**
     * 구분자가 켜스텀 구분자인 경우 불러져 주어진 문자열에서 구분자를 기준으로
     * 숫자를 추출해 합을 계산합니다 (helper function for calculation() )
     * @param custom 커스텀 구분자인 문자
     * @param eq  커스텀 구분자를 가진 계산할 문자열
     * @return 추출된 숫자의 합
     */
    private static int calc_helper2(char custom,String eq){
        int answer = 0;
        String regex = String.format("[%c]",custom);
        String[] values = eq.split(regex);
        for(String v: values){
            answer+=Integer.parseInt(v);
        }
        return answer;
    }

    /**
     * 구분자가 기본 구분자 , ; 일 경우 불러져 주어진 문저열에서 구분자를 기준으로
     * 숫자를 추출해 합을 계산합니다 (helper function for calculation() )
     * @param eq , ; 를 구분자로 가지는 계산할 문자열
     * @return 추출된 숫자의 합
     */
    private static int calc_helper(String eq){
        int answer = 0;
        String[] values = eq.split("[,:]");
        for(String v: values){
            answer+=Integer.parseInt(v);
        }

        return answer;
    }

    /**
     * 유저가 입력한 구분자를 기준으로 뒤의 문자열이 syntax를 따르고 있는지 확인
     * @param delim 커스텀(유저 지정) 구분자
     * @param command 구분자를 지정해놓은 문자열 그룹 (//~/n)
     * @param inline  커스텀 구분자를 가지는 계산할 문자열 (command 뒷부분)
     * @return true 뒤의 문자열이 syntax를 따르고 있을 경우, 아닐시 false
     */
    private static boolean isValidCustomSyntax(char delim,String command, String inline){
        String custom_regex = String.format("^[0-9]+([%c][0-9]+)*$",command.charAt(2));
        return Pattern.matches(custom_regex,inline);
    }

    /**
     * 유저가 입력한 문자열에서 디폴트 구분자 또는 커스텀 구분자를 기준으로 숫자를 추출해 합을 계산합니다.
     * @param inline 입력한 문자열
     * @return 문자열에 있는 모든 숫자의 합
     * @throws IllegalArgumentException
     *         입력한 문자열의 syntax가 올바르지 않을 경우
     */
    private static int calculation(String inline){
        if(inline.isEmpty()) return 0; // 그냥 split 한 셈 치고 처리..

        Pattern pattern = Pattern.compile(REGEX);
        Matcher matcher = pattern.matcher(inline);

        if(!matcher.matches())throw new IllegalArgumentException(); // check if there is an user specified delimiter
        String command = matcher.group(1);

        if(command==null) { // default delim
            if(!Pattern.matches(DEFAULT_REGEX,inline))throw new IllegalArgumentException(); // check the equation
            return calc_helper(inline);
        }

        // custom delim
        char delim = command.charAt(2);
        inline = inline.substring(5);//make a new regex
        if(!isValidCustomSyntax(delim,command,inline)) throw new IllegalArgumentException();// check the equation
        return calc_helper2(delim,inline);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String line = Console.readLine();
        int answer = calculation(line);
        System.out.println("결과 : "+ answer);
    }
}
