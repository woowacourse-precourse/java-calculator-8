package calculator.io;

import calculator.parsing.InputMetadata;

public class OutputDevice {
    private final FormatterRegistry formatterRegistry;

    public OutputDevice(FormatterRegistry formatterRegistry) {
        this.formatterRegistry = formatterRegistry;
    }

    public void printAdditionGuide() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
    }

    public void printResult(InputMetadata inputMetadata, int result) {
        formatterRegistry.format(inputMetadata, result);
    }
}