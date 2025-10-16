package calculator.service;

public class CalculatorService {

    public int calculate(String inputString) {
        //빈 문자열 입력 시 0 반환 (출력 → 결과 : 0)
        if (inputString.isEmpty()) {
            return 0;
        }
        //커스텀 구분자 추출
        String customDelimiter = extractCustomDelimiter(inputString);
        //커스텀 구분자와 구분자(,) & 구분자(:)를 이용하여 숫자+구분자 적용된 문자열 추출
        String parseString = parseNumberbyDelimiter(inputString, customDelimiter);
        //구분자 나누어서 합
        return sum(parseString, customDelimiter);

    }

    //커스텀 구분자 추출
    private String extractCustomDelimiter(String inputString) {
        if (inputString.contains("//")) {
            int delimiterStartIdx = inputString.indexOf("//");
            int delimiterEndIdx = inputString.indexOf("\\n");
            return inputString.substring(delimiterStartIdx + 2, delimiterEndIdx);
        }
        //ex: "//;\\n1,2,3;4"
        return null;
    }

    /*
    커스텀 구분자와 구분자(,) & 구분자(:)를 이용하여 숫자+구분자 적용된 문자열 추출
    "ex: //;\n1,2,3;4"
    커스텀 구분자 = ;
    customDelimiter = ';'
    1,2,3;4로 추출해내면 좋음
     */
    private String parseNumberbyDelimiter(String inputString, String customDelimiter) {
        String parseString = "";
        //커스텀 구분자 있는 경우
        if (customDelimiter != null) {
            String fullDelimiter = "//" + customDelimiter + "\\n";
            return parseString = inputString.replace(fullDelimiter, "");
        }
        //커스텀 구분자 없는 경우
        // , : 있을 수도 없을 수도
        return inputString;
    }

    //구분자 나누어서 합
    private int sum(String parseString, String customDelimiter) {
        String DelimiterRegex = customDelimiter != null
                ? "[" + customDelimiter + ",:]"
                : "[,:]";
        String[] numberArray = parseString.split(DelimiterRegex);
        int tmpSum = 0;
        for (String num : numberArray) {
            int number = Integer.parseInt(num);
            if (number <= 0) {
                throw new IllegalArgumentException("양수만 입력");
            }
            tmpSum += Integer.parseInt(num);
        }
        return tmpSum;
    }
}
