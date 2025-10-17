package calculator.controller;
import calculator.exception.Validator;
import calculator.service.CalculatorService;
import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculatorController {


    // Controller 메인 함수
    public void doCalculate(CalculatorService calculatorService) {
        Integer result = -1;
        String inputMessage = "";
        printMessage(Message.REQUEST_STRING_INPUT);

        // 입력값이 빈문자열인지 확인
        try {
            inputMessage = getInput();
        } catch (NoSuchElementException e) {
            result = 0;
            printMessage(String.format(Message.PRINT_FINAL_RESULT, result));
            return;
        }

        // 시작/끝 문자 확인
        Validator.checkFirst(inputMessage);
        Validator.checkLast(inputMessage);

        List<String> messageList = splitMessage(inputMessage);
        String numberString = messageList.get(0);

        // 사용자 구분자 있음
        if (messageList.size() == 2) {
            // TODO: 사용자 지정 구분자 등록 로직 추가해야함
            numberString = messageList.get(1);
        }
        result=calculatorService.useCalculate(numberString);

        // TODO: result를 실제 계산 값으로 수정 필요!
        printMessage(String.format(Message.PRINT_FINAL_RESULT, result));
    }

    // 사용자에게 출력하는 함수
    public void printMessage(String message) {
        System.out.println(message);
    }

    // 사용자의 입력을 받는 함수
    public String getInput() {
        String inputString = Console.readLine();
        return inputString;
    }

    // 처음 등장하는 숫자 기준 split
    public List<String> splitMessage(String inputMessage) {
        Integer idx = -1;
        List<String> convertedMessage = new ArrayList<>();
        Pattern pattern = Pattern.compile("[0-9]");
        Matcher matcher = pattern.matcher(inputMessage);

        if (matcher.find()) {
            idx=matcher.start();
        }

        if (idx==-1){
            convertedMessage.add(inputMessage);
            return convertedMessage;
        }

        convertedMessage.add(inputMessage.substring(0, idx));
        convertedMessage.add(inputMessage.substring(idx));
        return convertedMessage;

    }




}



