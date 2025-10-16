package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class Application {

    //구분자를 기준으로 분리한 숫자들의 형변환 및 누적합으로 합 반환하는 함수
    public static void calculateSum(String[] arr) {
        int sum = 0;

        //저장된 배열의 각 원소값들 정수형 형변환 및 누적합으로 결과 구하기
        for (int i = 0; i < arr.length; i++) {

            //공백인 경우 0 할당
            if(arr[i].isEmpty()){
                arr[i] = "0";
            }
            sum += Integer.parseInt(arr[i]);
        }

        System.out.println("결과 : " + sum);
    }

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String s= Console.readLine();
        int sum=0;

        char delimiter1 = ',';
        char delimiter2 = ':';
        char customDelimiter;

        //잘못된 값 1 : 아무것도 입력하지 않음
        if(s.isEmpty()){
            throw new IllegalArgumentException("no value entered");
        }

        //커스텀 구분자를 사용한 경우
        if(s.charAt(0)=='/'){

            //잘못된 값 2 : 커스텀 구분자 양식 오류
            if(s.charAt(1)!='/' || s.charAt(3)!='\\' || s.charAt(4)!='n'){
                throw new IllegalArgumentException("customDelimiter not found");
            }

            //커스텀 구분자 추출
            customDelimiter=s.charAt(2);

            //커스텀 구분자 사용 부분 문자열에서 제거
            s = s.substring(5);

            //split 함수 활용을 위한 regex 변수 작성
            String regex= Pattern.quote(String.valueOf(delimiter1))+"|"
                    +Pattern.quote(String.valueOf(delimiter2))+"|"
                    +Pattern.quote(String.valueOf(customDelimiter));

            //구분자를 기준으로 숫자 분리
            String[] arr=s.split(regex);

            //결과 출력 함수
            calculateSum(arr);
        }

        //커스텀 구분자를 사용하지 않은 경우
        else{

            //잘못된 값 3 : 양수로 시작하지 않음
            if(s.charAt(0)<49 ||  s.charAt(0)>57){
                throw new IllegalArgumentException("delimiter usage error");
            }

            //split 함수 활용을 위한 regex 변수 작성
            String regex= Pattern.quote(String.valueOf(delimiter1))+"|"
                    +Pattern.quote(String.valueOf(delimiter2));

            //구분자를 기준으로 숫자 분리
            String[] arr=s.split(regex);

            //결과 출력 함수
            calculateSum(arr);
        }
    }
}
