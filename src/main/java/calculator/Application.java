package calculator;

import config.AppConfig;


public class Application {
    public static void main(String[] args) {
        AppConfig appConfig = new AppConfig();
        appConfig.calculatorController().run();
    }
}
