package view;

import model.domain.Number;

public class OutputView {
    private final Number number;

    public OutputView(Number number) {
        this.number = number;
    }

    public void showOutput() {
        System.out.println("결과 : " + number);
    }
}
