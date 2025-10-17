package util;

import java.util.Random;

public final class RandomUtil {

    /**
     * 랜덤 문자열을 생성합니다. (a-z 소문자)
     *
     * @param length 랜덤 문자열 길이
     * @return 랜덤 문자열
     */
    public static String randomString(int length) {
        int leftLimit = 'a'; // 97
        int rightLimit = 'z'; // 122
        return new Random().ints(leftLimit, rightLimit + 1)
                .limit(length)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
                .toString();
    }

}