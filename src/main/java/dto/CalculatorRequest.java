package dto;

public class CalculatorRequest {

    String input;

    public CalculatorRequest(String input) {
        this.input = input;
    }


    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }
}
