package calculator;

import calculator.io.ConsoleInputHandler;
import calculator.io.ConsoleOutputHandler;

public class StringCalculator {

    public void startCalculator(){
        ConsoleOutputHandler consoleOutputHandler = new ConsoleOutputHandler();
        ConsoleInputHandler consoleInputHandler = new ConsoleInputHandler();

        consoleOutputHandler.showCaculatorStart();

        calculateByString(getCalculatingValue(consoleInputHandler));
    }

    private static String getCalculatingValue(ConsoleInputHandler consoleInputHandler) {
        return consoleInputHandler.getUserInput();
    }

    private static void calculateByString(String calculatingString) {
        // Validate Case 함수 -> 콤마 / 콜론 / 커스텀 구분자
        // 콤마면 1 or 열거형 comma 리턴
        // 콜론이면 2 or 열거형 콜론 리턴
        // 커스텀 구분자면 3 or 열거형 커스텀 리턴
        int type = extractValidType(calculatingString);
        System.out.println(type);

        // 만약 userString이 "" 라면
        // 리턴 0
        // 만약 userString이 유효한 문자열이라면
        //
        // 추출 작업 시작
        // 만약 userString이 유효하지 않은 문자열이라면
        // 에러 리턴
    }

    private static int extractValidType(String userString){
        String[] ifcommaStr = userString.split(",");
        String[] ifColonStr = userString.split(":");

        boolean isComma = canParseAsInteger(ifcommaStr);
        boolean isColon = canParseAsInteger(ifColonStr);

        if(isComma){
            return 1;
        }

        if(isColon){
            return 2;
        }

        return 0;
    }

    private static boolean canParseAsInteger(String[] ifcommaStr) {
        try {
            for (String s : ifcommaStr) {
                Integer.parseInt(s);
            }
        } catch (NumberFormatException e) {
            //throw new IllegalArgumentException();
            return false;
        }
        return true;
    }

}
