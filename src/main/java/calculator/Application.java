package calculator;

import camp.nextstep.edu.missionutils.Console;

class calculate{
    private String input;
    private int len;
    private int num;    //현재 파악중인 숫자
    private int count = 0;
    private int result = 0; //파악완료된 숫자를 더하여 저장
    public void input_and_calcuate(){
        System.out.println("덧셈할 문자열을 입력해주세요.");
        input = Console.readLine();
        len = input.length();

        for(int i = 0 ; i < len ; i++){
            //입력 받은 문자열을 문자 하나씩 판단하기 위한 변수 선언
            char currentChar = input.charAt(i);
            //문자 ;, 두가지가 있을 경우 지금까지 입력받은 숫자를 구분함
            if(currentChar == ';' || currentChar == ','){
                result += num;
                num = 0;
                count = 0;
            }
            //' ' 빈칸일 경우 숫자0으로 판단함
            else if(currentChar == ' '){
                num = num*count*10;
                count++;
            }
            //0~9의 문자를 숫자일 경우 저장함
            else if(currentChar <= '9' && currentChar >= '0'){
                num = num * count * 10 + (currentChar - '0');
                count++;
            }
            //'-'기호가 있을 경우 바로 뒤에 오는 문자가 숫자면 음수로 판단해 IllegalArgumentException을 발생시킴
            else if(currentChar =='-' && input.charAt(i+1) <= '9' && input.charAt(i+1) >= '0'){
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
        }
        //;, 구분 분자로 구분된 숫자를 결과값이랑 합함
        result += num;
    }
    //결과 실행
    public void run(){
        input_and_calcuate();
        System.out.println("결과 : " + result);
    }
}
public class Application {
    public static void main(String[] args) {
        new calculate().run();
    }
}
