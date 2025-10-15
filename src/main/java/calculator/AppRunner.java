// src/main/java/calculator/AppRunner.java
package calculator;

import calculator.io.Input;
import calculator.io.Output;
import calculator.service.StringCalculator;
import calculator.view.ResultFormatter;

public class AppRunner {
    private final Input in;
    private final Output out;
    private final String prompt;
    private final StringCalculator calculator;

    public AppRunner(Input in, Output out, StringCalculator calculator, String prompt) {
        this.in = in;
        this.out = out;
        this.prompt = prompt;
        this.calculator = calculator;
    }

    /**
     * A2: 프롬프트 출력 → 입력 읽기 → 합 계산 → "결과 : n" 출력
     */
    public void run() {
        out.println(prompt);
        String line = in.readLine();
        int sum = calculator.add(line);
        out.println(ResultFormatter.format(sum));
    }
}
