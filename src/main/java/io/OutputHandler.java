package io;

public interface OutputHandler {

    void showStartMessage();

    void showResult(String result);

    void showErrorMessage(String message);
}
