package calculator.common;

import calculator.domain.AddCalculator;
import calculator.port.in.Parser;
import calculator.port.in.PositiveNumberParser;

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
