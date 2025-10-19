package calculator.domain;

import java.util.List;

public record ExpressionTokens(List<String> values) {

  public ExpressionTokens(List<String> values) {
    this.values = List.copyOf(values);
  }
}
