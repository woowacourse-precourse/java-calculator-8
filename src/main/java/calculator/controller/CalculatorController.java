package calculator.controller;

import camp.nextstep.edu.missionutils.Console;

public class CalculatorController {

    // Controller 메인 함수
    public void doCalculate(){
        printMessage(Message.REQUEST_STRING_INPUT);

        String InputMessage=getInput();
        
        // TODO: 정수값(10)은 실제 계산 결과로 수정 필요!!
        printMessage(String.format(Message.PRINT_FINAL_RESULT,10));
    }

    // 사용자에게 출력하는 함수
    public void printMessage(String message){
        System.out.println(message);
    }

    // 사용자의 입력을 받는 함수
    public String getInput(){
        String InputString=Console.readLine();
        return InputString;
    }

}

