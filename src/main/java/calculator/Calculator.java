package calculator;

public class Calculator {
    public static int add(String input) {
        int result = 0; //계산 결과를 저장할 변수

        //입력값이 비어있거나 null이면 0을 반환
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String separate = ",|:"; //기본 구분자
        //만약 커스텀 구분자가 지정되는 경우
        if(input.startsWith("//")){
            int index = input.indexOf("\\n");
            String custom = input.substring(2, index); //"//"와 "\n"사이의 문자를 커스텀 구분자로 지정
            input = input.substring(index + 2);
            //substring(int startIndex, int endIndex)->startIndex부터 endIndex전까지의 문자열을 잘라서 반환
            //substring(int startIndex)->startIndex부터 마지막까지 문자열을 잘라서 반환
            input = input.replace(custom, ",");
        }
        input = input.replace(":", ",");  //구분자 전부 ","로 치환

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (!(Character.isDigit(ch)) && ch != ',') {  //숫자 또는 쉼표 외의 문자가 들어오면 예외처리
                throw new IllegalArgumentException("잘못된 구분자입니다.");
            }
        }

        //구분자 기준으로 숫자 분리
        String[] str = input.split(separate);

        //분리된 숫자를 result에 더함
        for (String s : str) {
            int num = Integer.parseInt(s); //(문자열 형태이므로 정수형으로 변환 필요)
            if (num < 0) {  //음수가 들어오면 예외처리
                throw new IllegalArgumentException("음수는 허용되지 않습니다");
            }
            result += num;
        }

        return result;
    }
}
