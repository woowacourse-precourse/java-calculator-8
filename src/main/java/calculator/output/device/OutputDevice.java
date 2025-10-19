package calculator.output.device;

import calculator.input.metadata.InputMetadata;
import calculator.output.formatter.FormatterRegistry;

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