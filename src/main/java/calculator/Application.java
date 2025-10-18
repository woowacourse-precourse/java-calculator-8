package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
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

    public static boolean getSeparator(String line, Character sep){
        char[] chs = line.trim().toCharArray();
        if(chs[0] != '\\'){
            return false;
        }
        if(chs[2] != '\n'){
            return false;
        }
        sep = new Charcter(chs[1]);
        return true;
    }
}
