package calculator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {

    public int add(String text) {
        // 빈 문자열 또는 null 값을 입력할 경우 0을 반환한다.
        if (text == null || text.isEmpty()) {
            return 0;
        }


        // 쉼표(,) 또는 콜론(:)을 기준으로 문자열을 분리
        String delimiter = "[,:]";
        String numbersText = text;

        // 커스텀 구분자 패턴
        if (text.startsWith("//")) {
            Matcher m = Pattern.compile("//(.)\\\\n(.*)").matcher(text);

            if (m.find()) {
                // m.group(1) : 커스텀 구분자
                delimiter = m.group(1);
                // m.group(2) : 숫자 부분
                numbersText = m.group(2);
            }
        }

        // 커스텀 구분자 + 쉼표(,) + 콜론(:)을 사용해 분리합니다.
        String[] numbers = numbersText.split(delimiter);
        int sum = 0;
        for (String numberStr : numbers) {
            //예외 처리
            try {
                int number = Integer.parseInt(numberStr);
                // 음수인지 확인
                if (number < 0) {
                    throw new IllegalArgumentException("음수는 허용되지 않습니다.");
                }
                sum += number;
            } catch (NumberFormatException e) {
                // 숫자로 변환할 수 없는 경우
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
            }
        }

        return sum;
    }
}
