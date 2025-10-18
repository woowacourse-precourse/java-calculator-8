package view;

public class ConsoleInput implements Input{

    //외부에서 생성 불가
    private ConsoleInput() {};

    public static ConsoleInput of () {
        return new ConsoleInput();
    }

    @Override
    public void printInput() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
    }
}
