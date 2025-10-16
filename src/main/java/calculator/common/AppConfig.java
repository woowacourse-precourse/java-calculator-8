package calculator.common;

import calculator.domain.AddCalculator;
import calculator.domain.Parser;
import calculator.domain.PositiveNumberAddCalculator;

public class AppConfig {
    AddCalculator getAddCalculator(){
        return new PositiveNumberAddCalculator();
    }
    Parser getParser(){
        return new Parser();
    }
    CustomConsole getCustomConsole(){
        return new CustomConsole();
    }
    DispatcherHandler getDispatcherHandler(){
        return new DispatcherHandler(getCustomConsole(),getParser(),getAddCalculator());
    }
    public void run(){
        getDispatcherHandler().handle();
    }
}
