// src/main/java/calculator/AppRunner.java
package calculator;

import calculator.io.Input;
import calculator.io.Output;

public class AppRunner {
    private final Input in;
    private final Output out;
    private final String prompt;

    public AppRunner(Input in, Output out, String prompt) {
        this.in = in;
        this.out = out;
        this.prompt = prompt;
    }

    /**
     * A2: 프롬프트 출력 → 입력 읽기 → 합 계산 → "결과 : n" 출력
     */
    public void run() {
        out.println(prompt);
        String line = in.readLine();
        out.println("결과 : " + line);
    }
}
