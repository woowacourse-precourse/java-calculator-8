package calculator.port.in;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Parser {
    private Set<String> splitor;

    public List<Long> parseLongs(String readLine){
        splitor = new HashSet<>(Set.of(",", ":"));
        validate(readLine);

        if(readLine.isBlank()){
            return List.of(0L);
        }
        return Arrays.stream(getCustomReadLine(readLine).split(getRegex(readLine)))
                .map(Long::parseLong)
                .toList();
    }
    private void validate(String readLine) {
        if (readLine == null)
            throw new IllegalArgumentException();
        if(readLine.isBlank())
            return ;
        if("0".equals(readLine)){
            throw new IllegalArgumentException("0만 있으면 안됨 ");
        }

        List<Long> result = Arrays.stream(getCustomReadLine(readLine).split(getRegex(readLine)))
                .map(Long::parseLong)
                .toList();

        if(result.isEmpty())
            throw new IllegalArgumentException("숫자 개수는 2개이상되야 연산가능함");
        if(result.size()==1){
            Long.parseLong(getCustomReadLine(readLine));
        }
    }
    private boolean isCustom(String readLine) {
        return readLine.length() >= 3 && readLine.startsWith("//") && readLine.substring(3).startsWith("\\n");
    }
    private String getCustomReadLine(String readLine) {
        if (isCustom(readLine)) {
            return readLine.substring(readLine.indexOf("n") + 1);
        }
        return readLine;
    }
    private String getRegex(String readLine) {
        if (isCustom(readLine)) {
            splitor.add(String.valueOf(readLine.charAt(2)));
        }
        return "[%s]".formatted(String.join("", splitor));
    }
}
