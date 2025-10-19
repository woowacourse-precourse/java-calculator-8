package calculator;

import calculator.io.ConsoleInputHandler;
import calculator.io.ConsoleOutputHandler;

public class StringCalculator {

    public void run(){
        ConsoleOutputHandler consoleOutputHandler = new ConsoleOutputHandler();
        ConsoleInputHandler consoleInputHandler = new ConsoleInputHandler();

        consoleOutputHandler.showCaculatorStart();
        String userString = consoleInputHandler.getUserInput();


        // Validate Case 함수 -> 콤마 / 콜론 / 커스텀 구분자 / 잘못된 구분자
        Seperator type = extractValidSeperator(userString);
        System.out.println(type);
    }


    // 사용자가 입력한 문자열이 어떤 Seprator를 가지고 있는지 확인
    private Seperator extractValidSeperator(String userString) {
        boolean isComma = isNormalSeperator(userString, ",");
        boolean isColon = isNormalSeperator(userString, ":");
        boolean isCustom = isCustomSeperator(userString);

        if (isComma) {
            return Seperator.COMMA;
        }

        if (isColon) {
            return Seperator.COLON;
        }

        if (isCustom) {
            return Seperator.CUSTOM;
        }

        return Seperator.WRONG_SEPERATOR;
    }

    // 구분자가 Comma, Colon 인지 확인하는 함수
    private boolean isCustomSeperator(String userString) {
        char[] userStringArr = userString.toCharArray();
        boolean front = false;
        boolean back = false;
        int secondBoarderIndex = 0;

        if(userStringArr[0] == '/' && userStringArr[1] == '/'){
            front = true;
        }

        for(int i = 2; i < userStringArr.length-1; i++){
            if(userStringArr[i] == '\\' && userStringArr[i+1] == 'n'){
                secondBoarderIndex = i;
                back = true;
            }
        }


        // 커스텀 구분자 구하기(여러 문자로 이루어졌을 경우 반영)
        if(secondBoarderIndex != 0) {
            int sepratorLength = secondBoarderIndex - 2;
            char[] seperatorCharArray = new char[sepratorLength];
            for (int i = 0; i < seperatorCharArray.length; i++) {
                seperatorCharArray[i] = userStringArr[i + 2];
            }
            String seperator = new String(seperatorCharArray);

            // 문자열 마지막에 커스텀 문자가 오는지 검증하기
            if(userString.endsWith(seperator)) {
                return false;
            }
        }

        if(front && back){
            return true;
        }

        return false;
    }

    // 구분자가
    private boolean isNormalSeperator(String userString, String Seperator) {
        String[] seperatedStr = userString.split(Seperator);

        try {
            for (String s : seperatedStr) {
                Integer.parseInt(s);
            }
        } catch (NumberFormatException e) {
            return false;
        }

        // split()이 맨 앞/뒤 구분자를 못잡는 경우를 대응
        char[] userStringArr = userString.toCharArray();

        String firstUserStr = String.valueOf(userStringArr[0]);
        String lastUserStr = String.valueOf(userStringArr[userStringArr.length-1]);

        if(firstUserStr.equals(Seperator) || lastUserStr.equals(Seperator)){
            return false;
        }

        return true;
    }

}
