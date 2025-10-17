package calculator.global.util;

public final class Strings {

    private Strings() {} // ✅ 인스턴스화 방지

    public static String strip(String s) {
        return s == null ? "" : s.strip();
    }

    public static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
