package service;

import constant.MessageConstant;

public class MessageService {
    public void printStartMessage() {
        System.out.println(MessageConstant.START_MESSAGE);
    }

    public void printResultMessage(Integer result) {
        System.out.println(MessageConstant.RESULT_MESSAGE + result);
    }
}
