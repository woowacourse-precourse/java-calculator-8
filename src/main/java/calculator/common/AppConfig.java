package calculator.common;

import calculator.domain.AddCalculator;
import calculator.domain.Parser;
import calculator.domain.PositiveNumberParser;

public class AppConfig {
    AddCalculator getAddCalculator(){
        return new AddCalculator();
    }
    Parser getParser(){
        return new PositiveNumberParser();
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
