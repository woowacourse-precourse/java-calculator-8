package calculator;

import domain.Sentence;
import service.UserService;

public class Calculator {
    private final UserService userService;

    Calculator() {
        userService = new UserService();
    }

    public void run() {
        Sentence sentence = new Sentence(userService.getUserSentence());
        System.out.println(sentence.getSentence());
    }
}
