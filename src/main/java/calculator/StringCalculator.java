package calculator;

public class StringCalculator {
    public int add(String text) {
        // null이거나 빈 문자열인지 확인하자.
        if (text == null || text.isEmpty()) {
            return 0;
        }

        String[] numbers = text.split(",:"); // , or : 기준으로 문자열 자르기
        int sum = 0;    // 합게를 저장할 변수.

        for (String number : numbers) {
            sum += Integer.parseInt(number); // 문자열을 숫자로 변환해서 sum에 더하기.
        }

        return sum;
    }
}
