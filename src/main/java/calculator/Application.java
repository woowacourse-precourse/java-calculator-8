package calculator;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String totalStr = Console.readLine();
        Set<Character> sepSet = new HashSet<>();
        sepSet.add(':');
        sepSet.add(',');
        CharHolder sep = new CharHolder();
        if(getSeparator(totalStr, sep)){
            sepSet.add(sep.value);
            totalStr = totalStr.substring(5);
        }
        List<Integer> numbers = getNumber(totalStr, sepSet);
        long result = 0L;
        for(Integer num:numbers){
            result += num;
        }
        System.out.println("결과 : "+result);
    }

    public static List<Integer> getNumber(String line, Set<Character> separators) throws IllegalArgumentException{
        List<Integer> numbers = new ArrayList<>();
        int tnsNum = 0;
        boolean lastNumberExists = false;
        for(char c : line.toCharArray()){
            if(separators.contains(c)){
                if(!lastNumberExists) throw new IllegalArgumentException();
                numbers.add(Integer.valueOf(tnsNum));
                tnsNum = 0;
                lastNumberExists = false;
            }
            else if(c >= '0' && c <= '9'){
                tnsNum = tnsNum * 10 + c - '0';
                lastNumberExists = true;
            }
            else{
                throw new IllegalArgumentException();
            }
        }
        if(lastNumberExists){
            numbers.add(Integer.valueOf(tnsNum));
        }
        return numbers;
    }

    public static boolean getSeparator(String line, CharHolder sepHolder){
        char[] chs = line.trim().toCharArray();
        if(chs[0] != '/' || chs[1] != '/'){
            return false;
        }
        if(chs[3] != '\\' && chs[4] != 'n'){
            return false;
        }
        if(chs[2] >= '0' && chs[2] <= '9') return false;
        sepHolder.value = chs[2];
        return true;
    }
}

class CharHolder {
    Character value;
}