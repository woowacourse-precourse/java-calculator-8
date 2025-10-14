package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    private static final String regex = "(^//.\\n)?([0-9]+)([,:][0-9]+)*";
    private static final String front_regex = "^//.\\n";

    private static int calc_helper2(String custom,String eq){
        int answer = 0;
        String delim = custom.charAt(2)+"";
        String[] values = eq.substring(5,eq.length()-1).split(delim);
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

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(inline);

        int answer = -1;
        if(matcher.matches()){ // check if there is an user specified delimiter
            String delim = matcher.group(1);
            if(delim==null) answer = calc_helper(inline);//TODO: use default delimters
            else answer = calc_helper2(delim,inline);// TODO: use user specified delimiter
        }else throw new IllegalArgumentException(); // doesn't match, throws exception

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
