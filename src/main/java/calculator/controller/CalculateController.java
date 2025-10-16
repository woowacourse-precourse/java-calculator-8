package calculator.controller;

import calculator.domain.Separator;
import calculator.view.InputView;
import calculator.view.OutputView;
import calculator.domain.Number;

import java.util.Arrays;
import java.util.List;

public class CalculateController {
    private InputView iv;
    private OutputView ov;

    public CalculateController(InputView iv, OutputView ov) {
        this.iv = iv;
        this.ov = ov;
    }

    public void run(){
        String input = iv.getInputStr();

        Number number = new Number();
        Separator separator = new Separator();

        String string = separator.replaceCustomSeparator(input);
        List<String> strLIst = Arrays.asList(string.split(""));

        calculate(strLIst, number, separator);
        ov.printResult(number.getNumberHap());
    }

    public void calculate(List<String> strLIst, Number number, Separator separator){
        for (String str:strLIst){
            try{
                Integer i = Integer.parseInt(str);
                number.insertNumber(i);
            } catch(NumberFormatException e){
                separator.isSeparatorExist(str);
                number.addNumberHap();
            }
            finally {
                number.addNumberHap();
            }
        }
    }
}
