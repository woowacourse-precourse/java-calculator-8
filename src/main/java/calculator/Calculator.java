package calculator;

public class Calculator {

    // 덧셈 계산 수행
    public int calculate(String input) {

        if (input.isEmpty()) {
            return 0;
        }

        // 기본 구분자: 쉼표 또는 콜론으로 토큰 추출
        String[] tokenArr = input.trim().split(",|:");

        int sumOfTokens = 0;
        for (String token : tokenArr) {
            token = token.trim();
            if (token.isEmpty()) {
                continue;
            }
            sumOfTokens += Integer.parseInt(token);
            System.out.println(sumOfTokens);
        }

        // for logging
        // System.out.println("final sum: " + sumOfTokens + "\n");

        // 토큰 값의 합 반환
        return sumOfTokens;
    }
}
