package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        try {
            // 1. 입력 받기
            String input = InputClass.readExpressionInput();

            // 2. 구분자 추출
            DelimiterExtractionResult extractionResult = DelimiterExtractor.extract(input);

            // 3. 숫자로 변환
            Delimiter delimiter = extractionResult.delimiters();
            String expression = extractionResult.expression();
            var numbers = NumberParser.parsePositiveInts(delimiter, expression);

            // 4. 합 계산
            int sum = SumCalculator.sumOf(numbers);

            // 5. 결과 출력
            OutputClass.printResult(sum);


        } finally {
            Console.close();
        }



    }
}
