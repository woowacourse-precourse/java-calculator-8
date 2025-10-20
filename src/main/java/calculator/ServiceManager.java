package calculator;

public class ServiceManager {
    InputReader input = new InputReader();
    CalculationService calculationService = new CalculationService();
    OutputWriter outputWriter = new OutputWriter();

    public void run() {
        outputWriter.printCalculationRequest();
        String formula = input.readCalculation();
        int result = calculationService.calculate(formula);
        outputWriter.printCalculationResponse(result);
    }


}
