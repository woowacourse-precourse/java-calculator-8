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
            Matcher m = Pattern.compile("//(.)\n(.*)").matcher(text);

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
            sum += Integer.parseInt(numberStr);
        }

        return sum;
    }
}
