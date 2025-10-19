package calculator.view;

public class OutputView {

    // 사용자에게 보여줘야할 뷰를 만드는 공간입니다.
    // todo : 가이드 라인(커스텀 구분사 사용법)
    // todo : 기본 구분자

    public static void printWelcome(){
        System.out.println("양수 덧셈 계산기입니다!");
        System.out.println("가이드를 보고싶으시면 guide를 입력해주새요!");
        printExit();
        System.out.println("");
    }

    public static void printGuideLine(){
        System.out.println("가이드 라인을 알려드립니다!");
        System.out.println("❌ 음수 사용 안됩니다!");
        System.out.println("❌ 소수 사용 안됩니다!");
        System.out.println("❌ 단어 사용 안됩니다!");
        System.out.println("🗂️ 숫자는 반드시 구분자를 이용해서 구분해주세요!");
        System.out.println("🗂 구분자는 :와 , 입니다!");
        System.out.println("🛠️ 사용자께서 커스텀 구분자도 만드실수 있습니다!");
        System.out.println("🛠 커스텀 구분자 사용법을 알고 싶으시면 custom을 입력해주세요!");
        printExit();
    }

    public static void printCustomSeparator(){
        System.out.println("커스텀 구분자 생성 방법을 알려드리겠습니다!");
        System.out.println("커스텀 구분자는 ///와 \\n 사이에 생성하고 싶은 구분자를 입력하시면 됩니다!");
        System.out.println("주의 사항");
        System.out.println("문자와 숫자는 구분자로 지정할 수 없습니다");
    }

    public static void printResult(int result){
        System.out.println("모든 양수의 합: " + result);
    }

    public static void printExit(){
        System.out.println("종료를 원하시면 exit를 입력해주세요!");
    }
}
