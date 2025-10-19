package calculator;

import domain.Sentence;
import java.util.List;
import service.MessageService;
import service.NumberService;
import service.SentenceService;
import service.UserService;

public class Calculator {
    private final UserService userService;
    private final SentenceService sentenceService;
    private final NumberService numberService;
    private final MessageService messageService;

    Calculator() {
        userService = new UserService();
        sentenceService = new SentenceService();
        numberService = new NumberService();
        messageService = new MessageService();
    }

    public void run() {
        messageService.printStartMessage();

        // 문자열 입력받기
        Sentence sentence = new Sentence(userService.getUserSentence());

        // 문자열에서 커스텀 구분자를 찾아 저장하기
        List<Character> customSeparators = sentenceService.getCustomSeparators(sentence.getSentence());
        sentence.addSeparators(customSeparators);

        // 문자열에서 숫자 추출
        List<Integer> numbers = numberService.getNumbers(sentence.getSentence(), sentence.getSeparators());

        messageService.printResultMessage(numberService.getSum(numbers));
    }
}
