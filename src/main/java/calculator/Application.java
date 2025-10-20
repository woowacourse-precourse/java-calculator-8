package calculator;

public class Application {
    private static final boolean DEBUG = false;
    private static void dbg(String msg) { 
        if (DEBUG) System.err.println("[DEBUG] " + msg);
    }
    private static String show(String s) {
        return s == null ? "null" : s.replace("\r","\\r").replace("\n","\\n");
    }
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
    }
}
