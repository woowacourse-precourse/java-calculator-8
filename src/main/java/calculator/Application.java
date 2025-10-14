package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String s= Console.readLine();
        int sum=0;

        //구분자를 기준으로 문자열 나누어 배열에 저장
        String[] arr=s.split(",|:");

        //저장된 배열의 각 원소값들 정수형 형변환 및 누적합으로 결과 구하기
        for(int i=0; i<arr.length; i++){
            sum+=Integer.parseInt(arr[i]);
        }

        System.out.println("결과 : "+sum);
    }
}
