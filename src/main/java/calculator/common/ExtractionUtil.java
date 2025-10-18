package calculator.model;

import calculator.common.Body;
import calculator.common.ParseResultDto;
import calculator.utils.ValidatorUtil;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtractionUtil {
    private static final String CUSTOM_HEADER_REGEX = "^//(?<delim>.+?)\\n(?<body>[\\s\\S]*)$";
    private static final Pattern CUSTOM_HEADER =
            Pattern.compile(CUSTOM_HEADER_REGEX, Pattern.DOTALL);
    private static final Set<String> DEFAULT_DELIMITERS = Set.of(",", ":");

    public static ParseResultDto parse(final String raw) {
        ValidatorUtil.requireNonNull(raw);

        final Matcher matcher = CUSTOM_HEADER.matcher(raw);
        final boolean matched = matcher.matches();
        final boolean headerPresent = raw.startsWith("//");

        ValidatorUtil.requireValidHeader(headerPresent, matched);

        if (!matched) {
            return new ParseResultDto(new Body(raw), DEFAULT_DELIMITERS, buildSplitRegex(DEFAULT_DELIMITERS));
        }

        final String headerDelim = matcher.group("delim");
        ValidatorUtil.validateCustomDelimiter(headerDelim);

        final LinkedHashSet<String> tokens = new LinkedHashSet<>(DEFAULT_DELIMITERS);
        expandCharsAsDelimiters(headerDelim, tokens);       // ★ 핵심 변경 지점

        final String body = matcher.group("body");
        return new ParseResultDto(new Body(body), Set.copyOf(tokens), buildSplitRegex(tokens));
    }

    private static String buildSplitRegex(final Set<String> tokens) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (String t : tokens) {
            if (!first) {
                sb.append('|');
            }
            sb.append(Pattern.quote(t));
            first = false;
        }
        return sb.toString();
    }
    
    private static void expandCharsAsDelimiters(final String delim, final LinkedHashSet<String> out) {
        if (delim == null || delim.isEmpty()) {
            return;
        }
        for (int i = 0; i < delim.length(); i++) {
            char c = delim.charAt(i);
            out.add(String.valueOf(c));
        }
    }
}
