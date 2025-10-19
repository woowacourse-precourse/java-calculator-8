package calculator;

import java.util.*;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // Scanner 클래스를 가져와서 입력 받기
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        Integer curr = 0, ans = 0;
        String userInput = Console.readLine();
        List<Character> delimiter = new ArrayList<>(Arrays.asList(':', ','));

        // "//"로 시작하는지 확인 후 줄바꿈이 있는지 보고
        if(userInput.startsWith("//")){
            int nextlineIndex = userInput.indexOf("\\n");
            if(nextlineIndex == 3){
                delimiter.add(userInput.charAt(nextlineIndex-1));
                curr = nextlineIndex+2;
            } else{
                throw new IllegalArgumentException("잘못된 값이 입력 되었습니다.");
            }
        }

        String text = "";
        for(int i = curr; i < userInput.length(); i++){
            Character ch = userInput.charAt(i);
            if(ch >= '0' && ch <= '9' ){
                text += ch;
            }
            else if(delimiter.contains(ch)){
                ans += Integer.parseInt(text);
                text = "";
            }
            else{
                throw new IllegalArgumentException("잘못된 값이 입력 되었습니다.");
            }
        }
        if(!text.isEmpty()){
            ans += Integer.parseInt(text);
        }
        System.out.println("결과 : " + ans);
    }
}
