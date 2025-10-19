package config;

import controller.CalculatorController;
import domain.Delimiter;
import domain.CalculatorService;
import view.ConsoleInput;
import view.ConsoleOutput;
import view.Input;
import view.Output;

// Factory 객체
public class AppConfig {

    // 외부에서 생성 불가
    private AppConfig() {};


    public static CalculatorController calculatorController() {
        Delimiter delimiter = new Delimiter("[,:]");
        CalculatorService service = CalculatorService.of(delimiter); // 싱글톤
        Input input = ConsoleInput.of();//싱글톤
        Output output = ConsoleOutput.of();// 싱글톤
        return CalculatorController.of(input, output, service); //싱글톤
    }

}
