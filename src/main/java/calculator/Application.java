package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        int sum = 0;
        StringBuilder prevSubstr = new StringBuilder();
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String numStr = Console.readLine();
        for(int i=0;i<numStr.length();i++){
            if(numStr.charAt(i) == ',' || numStr.charAt(i) == ':'){
                sum += Integer.parseInt(prevSubstr.toString());
                prevSubstr.setLength(0);
            }else{
                prevSubstr.append(numStr.charAt(i));
            }
        }
        if(!prevSubstr.isEmpty())
            sum += Integer.parseInt(prevSubstr.toString());
        System.out.println(sum);
    }
}
