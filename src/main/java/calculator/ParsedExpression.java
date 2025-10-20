package calculator;

import java.util.List;

record ParsedExpression(List<String> delimiters, String payload) {
}