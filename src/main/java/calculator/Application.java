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
        // TODO: 프로그램 구현
    }
}
