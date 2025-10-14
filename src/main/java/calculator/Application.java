package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    private static final String REGEX = "^(//.\\\\n)?[0-9]+(.[0-9]+)*$";
    private static final String DEFAULT_REGEX ="^[0-9]+([,:][0-9]+)*$";

    private static int calc_helper2(char custom,String eq){
        int answer = 0;
        String regex = String.format("[%c]",custom);
        String[] values = eq.split(regex);
        for(String v: values){
            answer+=Integer.parseInt(v);
        }
        return answer;
    }

    private static int calc_helper(String eq){
        int answer = 0;
        String[] values = eq.split("[,:]");
        for(String v: values){
            answer+=Integer.parseInt(v);
        }

        return answer;
    }


    private static int calculation(String inline){
        if(inline.isEmpty()) return 0; // 그냥 split 한 셈 치고 처리..

        Pattern pattern = Pattern.compile(REGEX);
        Matcher matcher = pattern.matcher(inline);
        int answer = -1;

        if(matcher.matches()){ // check if there is an user specified delimiter
            String command = matcher.group(1);
            if(command==null) { // default delim
                if(!Pattern.matches(DEFAULT_REGEX,inline))throw new IllegalArgumentException(); // check the equation
                answer = calc_helper(inline);
            }
            else { // custom delim
                char delim = command.charAt(2);
                inline = inline.substring(5);
                String custom_regex = String.format("^[0-9]+([%c][0-9]+)*$",delim);          //make a new regex
                if(!Pattern.matches(custom_regex,inline)) throw new IllegalArgumentException();// check the equation
                answer = calc_helper2(delim,inline);
            }
        }else throw new IllegalArgumentException(); // if command doesn't match, throws exception

        return answer;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String line = Console.readLine();
        int answer = calculation(line);
        System.out.println("결과 : "+ answer);
    }
}
