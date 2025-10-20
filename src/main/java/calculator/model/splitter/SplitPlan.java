package calculator.model.splitter;

import calculator.model.delimiter.DelimiterPolicy;

public record SplitPlan(DelimiterPolicy policy, String numbers) {}
