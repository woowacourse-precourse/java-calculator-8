package calculator;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

	// 기본 구분자
	private static final String[] DEFAULT_DELIMS = {",", ":"};

	// 헤더 파싱: //; \n ...  또는 //[*][%]\n...  또는 //[]\n... (빈 구분자)
	private static final Pattern HEADER =
		Pattern.compile("^//(?<ds>(?:\\[.*?])+|.)\\n(?<body>[\\s\\S]*)$");

	// 대괄호 내부 구분자 추출
	private static final Pattern BRACKETED = Pattern.compile("\\[([^\\]]*)\\]");

	// 숫자: 0 또는 양의 정수 (연속 구분자 -> 빈 토큰은 0이 되므로 0 허용)
	private static final Pattern NON_NEG_INT = Pattern.compile("^(0|[1-9][0-9]*)$");

	private Calculator() {}

	public static int add(String rawInput) {
		if (rawInput == null) return 0;

		String input = normalize(rawInput);
		if (input.isBlank()) return 0;

		Parsed parsed = parse(input);                  // 구분자/본문 파싱
		List<String> delims = parsed.delims;
		String body = parsed.body;

		if (parsed.hasEmptyDelimiter) {
			// 빈 구분자: 본문에서 모든 정수(음수 포함 여부 정책상 음수 금지) 찾아 합산
			return sumAllIntegersInText(body);
		}

		String regex = buildSplitRegex(delims);        // 구분자 정규식 조합
		String[] tokens = body.split(regex, -1);       // -1: 연속 구분자 -> 빈 토큰 유지

		long sum = 0L;
		for (String tok : tokens) {
			String t = tok.trim();
			int v = 0;

			if (!t.isEmpty()) {
				// 숫자 형식 검증 (0 허용, 음수 금지)
				if (!NON_NEG_INT.matcher(t).matches()) {
					throw new IllegalArgumentException("숫자 형식 아님");
				}
				v = Integer.parseInt(t);
			}
			// 합계 오버플로우 방지
			try {
				sum = Math.addExact(sum, v);
			} catch (ArithmeticException ex) {
				throw new IllegalArgumentException("합계 초과");
			}
		}
		return (int) sum;
	}

	// 입력 정규화: "..." 래핑 제거, \n 이스케이프 처리
	private static String normalize(String s) {
		s = s.trim();
		if (s.length() >= 2 && s.startsWith("\"") && s.endsWith("\"")) {
			s = s.substring(1, s.length() - 1);
		}
		// 역슬래시-n 을 실제 개행으로
		s = s.replace("\\n", "\n");
		return s;
	}

	private static Parsed parse(String input) {
		Matcher m = HEADER.matcher(input);
		if (!m.matches()) {
			// 기본 구분자 사용
			return new Parsed(Arrays.asList(DEFAULT_DELIMS), input, false);
		}

		String ds = m.group("ds");
		String body = m.group("body");

		List<String> delims = new ArrayList<>();
		boolean hasEmpty = false;

		if (ds.startsWith("[")) {
			Matcher dm = BRACKETED.matcher(ds);
			while (dm.find()) {
				String d = dm.group(1);   // 대괄호 안 내용 (빈 문자열 허용)
				if (d.isEmpty()) hasEmpty = true;
				delims.add(d);
			}
		} else {
			delims.add(ds);
		}

		// 커스텀에 기본 구분자 금지(쉼표/콜론 금지)
		for (String d : delims) {
			if (",".equals(d) || ":".equals(d)) {
				throw new IllegalArgumentException("커스텀 구분자로 쉼표/콜론은 불가");
			}
		}

		// 커스텀 없으면 기본 구분자 추가
		if (delims.isEmpty()) {
			delims.addAll(Arrays.asList(DEFAULT_DELIMS));
		}

		return new Parsed(delims, body, hasEmpty);
	}

	private static String buildSplitRegex(List<String> delims) {
		// 각 구분자를 정규식 이스케이프 후 | 로 조합
		return String.join("|", delims.stream().map(Pattern::quote).toList());
	}

	// 빈 구분자일 때: 본문에 등장하는 모든 "정수(0 이상만 허용)"를 찾아 합산
	private static int sumAllIntegersInText(String body) {
		Matcher num = Pattern.compile("(0|[1-9][0-9]*)").matcher(body);
		long sum = 0L;
		while (num.find()) {
			int v = Integer.parseInt(num.group());
			try {
				sum = Math.addExact(sum, v);
			} catch (ArithmeticException ex) {
				throw new IllegalArgumentException("합계 초과");
			}
		}
		return (int) sum;
	}

	private static final class Parsed {
		final List<String> delims;
		final String body;
		final boolean hasEmptyDelimiter;

		Parsed(List<String> delims, String body, boolean hasEmptyDelimiter) {
			this.delims = delims;
			this.body = body;
			this.hasEmptyDelimiter = hasEmptyDelimiter;
		}
	}
}