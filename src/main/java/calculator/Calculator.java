package calculator;

public class Calculator {

    public static int add(String input) {
        if(input.isEmpty()) return 0;

        // 커스텀 구분자 형식 확인
        if(input.startsWith("//") && !input.contains("\\n")) {
            throw new IllegalArgumentException("잘못된 구분자 형식");
        }

        // 커스텀 구분자 있는지 없는지 확인
        String seperator = "[,:]";
        if(input.startsWith("//")) {
            int index = input.indexOf("\\n");
            seperator = input.substring(2,index);
            input = input.substring(index+2);
        }

        // 숫자 구분자로 쪼개기
        String[] numbers = input.split(seperator);

        // 계산과 숫자 형식 검증
        int sum = 0;
        for(String number : numbers) {
            char c = number.charAt(0);
            if(c < '0' || c > '9') throw new IllegalArgumentException("잘못된 숫자 형식");

            int parsedNumber = Integer.parseInt(number);

            if(parsedNumber < 0) throw new IllegalArgumentException("음수 불가능");
            sum += parsedNumber;
        }

        return sum;
    }
}
