package calculator.output.formatter;

public class JsonResultFormatter implements ResultFormatter {
    @Override
    public boolean supports(String format) {
        return format.trim().equalsIgnoreCase("json");
    }

    @Override
    public void printResult(int result) {
        System.out.println("{ \"결과\": " + result + " }");
    }
}
