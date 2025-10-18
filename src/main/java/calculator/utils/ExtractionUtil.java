package calculator.utils;

import calculator.common.Body;
import calculator.common.ParseResultDto;
import calculator.model.Delimiters;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtractionUtil {
    private static final String CUSTOM_HEADER_REGEX =
            "^//(?<header>.*?)\\n(?<body>[\\s\\S]*)$";
    private static final Pattern CUSTOM_HEADER =
            Pattern.compile(CUSTOM_HEADER_REGEX, Pattern.DOTALL);

    private ExtractionUtil() {
    }

    public static ParseResultDto parse(final String raw) {
        ValidatorUtil.requireNonNull(raw);

        Matcher matcher = CUSTOM_HEADER.matcher(raw);
        boolean matched = matcher.matches();
        boolean headerPresent = raw.startsWith("//");

        ValidatorUtil.requireValidHeader(headerPresent, matched);

        if (!matched) {
            Delimiters defaults = Delimiters.defaultDelimiters();
            return new ParseResultDto(new Body(raw), defaults.getTokens(), defaults.getRegex());
        }

        String header = matcher.group("header");
        ValidatorUtil.validateCustomDelimiter(header); // 숫자 포함 금지

        Delimiters delimiters = Delimiters.defaultDelimiters().addFromHeader(header);
        String body = matcher.group("body");

        return new ParseResultDto(new Body(body), delimiters.getTokens(), delimiters.getRegex());
    }
}
