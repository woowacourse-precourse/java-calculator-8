package calculator.domain;

public class StringCalculator {
    public int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }
        String trimmed = input.trim();

        if (trimmed.contains(",") ||  trimmed.contains(":")) {
            String[] tokens = trimmed.split("[,:]");
            int sum = 0;
            for (String t : tokens) {
                sum += Integer.parseInt(t.trim());
            }
            return sum;
        }


        try{
            return Integer.parseInt(trimmed);
        } catch (NumberFormatException e){
            throw new UnsupportedOperationException("아직 구현되지 않았습니다.");
        }
    }
}
