package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        String textArray[];
        
        if (input.contains("//") && input.contains("\\n")) {
        	if (input.startsWith("//")) {
        		String tempArray[] = input.split("//|\\\\n");
        		textArray = tempArray[2].split(",|" + tempArray[1] + "|:");
        	} else {
        		throw new IllegalArgumentException("잘못된 입력입니다.");
        	}
        } else {
        	textArray = input.split(",|:");
        }
        
        try {
        	int result = 0;
        	for(String num : textArray) {
        		if (Integer.parseInt(num) > 0) {
        			result += Integer.parseInt(num);
        		} else {
        			throw new IllegalArgumentException("잘못된 입력입니다.");
        		}
        	}
        	
        	System.out.println("결과 : " + result);
        } catch (NumberFormatException e) {
        	throw new IllegalArgumentException("잘못된 입력입니다.");
        }
    }
}
