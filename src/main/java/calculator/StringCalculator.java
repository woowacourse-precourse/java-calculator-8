package calculator;

public class StringCalculator {

    public int add(String text) {
        // 빈 문자열 또는 null 값을 입력할 경우 0을 반환한다.
        if (text == null || text.isEmpty()) {
            return 0;
        }


        // 쉼표(,) 또는 콜론(:)을 기준으로 문자열을 분리
        String[] numbers = text.split("[,:]");
        int sum = 0;
        for (String numberStr : numbers) {
            // 문자열을 실제 숫자로 변환하여 sum에 더한다.
            sum += Integer.parseInt(numberStr);
        }
        // 최종 합계를 반환
        return sum;
    }
}
