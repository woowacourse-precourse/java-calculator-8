package calculator;

import calculator.application.CalculateApplication;
import calculator.config.AppConfig;

public class Application {

    public static void main(String[] args) {
        AppConfig appConfig = new AppConfig();
        CalculateApplication calculateApplication = new CalculateApplication(appConfig);
        calculateApplication.run();
    }
}
