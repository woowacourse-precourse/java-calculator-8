package calculator;

import calculator.io.InputHandler;
import calculator.io.OutputHandler;

public class StringCalculator {
    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;

    public StringCalculator(InputHandler inputHandler, OutputHandler outputHandler){
        this.inputHandler = inputHandler;
        this.outputHandler = outputHandler;
    }


    public void run() throws IllegalArgumentException {
        outputHandler.showCaculatorStart();
        String userString = inputHandler.getUserInput();

        if (isEmptyString(userString)) {
            return;
        }

        Seperator type = extractValidSeperator(userString);
        int result = calculatedBySeperator(type, userString);
        outputHandler.showCalculatorResult(result);
    }


    private boolean isEmptyString(String userString) {
        if(userString.isEmpty()){
            outputHandler.showZeroResult();
            return true;
        }
        return false;
    }


    private Seperator extractValidSeperator(String userString) {
        boolean isNormal = isValidNormalSeperator(userString, "[,:]");
        boolean isCustom = isValidCustomSeperator(userString);

        if (isNormal) {
            return Seperator.NORMAL;
        }

        if (isCustom) {
            return Seperator.CUSTOM;
        }

        return Seperator.WRONG_SEPERATOR;
    }

    private boolean isValidNormalSeperator(String userString, String seperator) {
        String[] seperatedStr = userString.split(seperator);

        try {
            if (isNotTransformedToInt(seperatedStr)){
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }

        // split()이 맨 앞/뒤 구분자를 못잡는 경우를 대응
        char[] userStringArr = userString.toCharArray();
        String firstUserStr = String.valueOf(userStringArr[0]);
        String lastUserStr = String.valueOf(userStringArr[userStringArr.length-1]);

        if(firstUserStr.equals(",") || lastUserStr.equals(",") || firstUserStr.equals(":") || lastUserStr.equals(":")){
            return false;
        }

        return true;
    }

    private boolean isValidCustomSeperator(String userString) {
        if(userString.length() < 5){
            return false;
        }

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

        if(!(front && back)){
            return false;
        }

        String seperator = "";

        if(secondBoarderIndex != 0) {
            int sepratorLength = secondBoarderIndex - 2;
            char[] seperatorCharArray = new char[sepratorLength];
            for (int i = 0; i < seperatorCharArray.length; i++) {
                seperatorCharArray[i] = userStringArr[i + 2];
            }
            seperator = new String(seperatorCharArray);

            // 문자열 마지막에 커스텀 문자가 오는지 검증하기
            if(userString.endsWith(seperator)) {
                return false;
            }
        }

        int targetLength = userStringArr.length - (secondBoarderIndex + 2);
        char[] seperatorArray = new char[targetLength];

        for (int i = 0; i < targetLength; i++) {
            seperatorArray[i] = userStringArr[i + secondBoarderIndex+2];
        }

        String targetString = new String(seperatorArray);
        String[] seperatedStr = targetString.split(seperator);

        try {
            if (isNotTransformedToInt(seperatedStr)){
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }

        return false;
    }

    private boolean isNotTransformedToInt(String[] seperatedStr) {
        for (String s : seperatedStr) {
            if (Integer.parseInt(s) < 0) {
                return true;
            }
        }
        return false;
    }


    private int calculatedBySeperator(Seperator type, String userString) throws IllegalArgumentException {
        int sum = 0;

        if(type == Seperator.NORMAL){
            String[] seperatedStr = userString.split("[,:]");

            for (String s : seperatedStr) {
                sum += Integer.parseInt(s);
            }

            return sum;
        }


        if(type == Seperator.CUSTOM){
            char[] userStringArr = userString.toCharArray();
            int integerStartIndex = 0;

            for(int i = 2; i < userStringArr.length-1; i++){
                if(userStringArr[i] == '\\' && userStringArr[i+1] == 'n'){
                    integerStartIndex = i+2;
                    break;
                }
            }

            int integerLength = userStringArr.length - integerStartIndex;
            char[] seperatorCharArray = new char[integerLength];

            for (int i = integerStartIndex; i < userStringArr.length; i++) {
                seperatorCharArray[i - integerStartIndex] = userStringArr[i];
            }

            String seperatorStringArray = new String(seperatorCharArray);


            int sepratorLength = integerStartIndex -4;
            char[] seperatorArray = new char[sepratorLength];
            for (int i = 0; i < seperatorArray.length; i++) {
                seperatorArray[i] = userStringArr[i + 2];
            }

            String seperator = new String(seperatorArray);


            String[] seperatedStr = seperatorStringArray.split(seperator);
            for (int j = 0; j < seperatedStr.length; j++) {
                sum += Integer.parseInt(seperatedStr[j]);
            }

            return sum;
        }


        if(type == Seperator.WRONG_SEPERATOR){
            throw new IllegalArgumentException();
        }

        return sum;
    }

}