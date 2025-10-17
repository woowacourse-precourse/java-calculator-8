package calculator.domain;

import calculator.extractor.CustomDelimiterExtractor;
import calculator.extractor.NumberExtractor;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class DelimiterFactory {

    private final CustomDelimiterExtractor customDelimiterExtractor = new CustomDelimiterExtractor();

    public List<Delimiter> getDelimiters(String data) {

        if(!data.startsWith("//")){
            return List.of(new DefaultDelimiter(","), new DefaultDelimiter(":"));
        }

        String[] split = data.split(Pattern.quote("\\n"));
        List<Delimiter> list = new ArrayList<>(customDelimiterExtractor.parseCustomDelimiter(split[0]).stream()
                .map((m) -> (Delimiter) new CustomDelimiter(m))
                .toList());
        list.add(new DefaultDelimiter(","));
        list.add(new DefaultDelimiter(":"));

        return List.copyOf(list);
    }
}
