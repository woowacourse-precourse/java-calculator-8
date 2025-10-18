package calculator;

import java.util.*;
//import camp.nextstep.edu.missionutils;

public class Application {
    public static void main(String[] args) {
        // Console data = new Console();
        // data.readLine();
    }

    public static List<Integer> getNumber(String line, Set<Character> separators){
        List<Integer> numbers = new ArrayList<>();
        int tnsNum = 0;
        boolean lastNumberExists = false;
        for(char c : line.toCharArray()){
            if(separators.contains(c)){
                numbers.add(Integer.valueOf(tnsNum));
                tnsNum = 0;
                lastNumberExists = false;
            }
            else if(c >= '0' && c <= '9'){
                tnsNum = tnsNum * 10 + c - '0';
                lastNumberExists = true;
            }
        }
        if(lastNumberExists){
            numbers.add(Integer.valueOf(tnsNum));
        }
        return numbers;
    }

    public static boolean getSeparator(String line, CharHolder sepHolder){
        char[] chs = line.trim().toCharArray();
        if(chs[0] != '\\'){
            return false;
        }
        if(chs[2] != '\n'){
            return false;
        }
        sepHolder.value = chs[1];
        return true;
    }
}

class CharHolder {
    Character value;
}