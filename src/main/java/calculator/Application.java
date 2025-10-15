package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class Application {
    public static void main(String[] args) {

        String input;
        Set<Character> delimiters = new HashSet<>(Arrays.asList(',', ':'));
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        input = Console.readLine();

        if(input.isEmpty())
            input = "0";

        String delimiter = "";
        if(input.startsWith("//")){
            int nl = input.indexOf("\\n");
            if(nl == -1) nl = input.indexOf("\n");
            if(nl == -1) throw new IllegalArgumentException();
            delimiter =  input.substring(2, nl);
            if(delimiter.length() != 1) throw new IllegalArgumentException();
            if (Character.isDigit(delimiter.charAt(0))) throw new IllegalArgumentException();
            input = input.substring(nl + 2);
        }

        if(delimiter.length() == 1)
            delimiters.add(delimiter.charAt(0));

        List<String> list = new ArrayList<>();
        StringBuilder buf = new StringBuilder();
        for(char ch : input.toCharArray()){
            if (delimiters.contains(ch)) {
                list.add(buf.toString());
                buf.setLength(0);
            }
            else buf.append(ch);
        }
        list.add(buf.toString());

        String[] tokens = list.toArray(String[]::new);
        int sum = 0;
        for(String token : tokens) {
            if(token.isEmpty()) throw new IllegalArgumentException();
            if(!token.chars().allMatch(Character::isDigit)) throw new IllegalArgumentException();
            sum += Integer.parseInt(token);
        }

        System.out.println("결과 : " + sum);

    }
}
