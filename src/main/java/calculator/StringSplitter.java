package calculator;

import java.util.regex.Pattern;

public class StringSplitter {

  public String[] stringSplitter(String text) {
    String delimiter = findDelimiter(text);
    String[] splitString;
    //null 이면 사용자 커스텀 구분자가 없는 것
    if (delimiter == null) {
      splitString = text.split("[,;]");
    } else {
      //substring 를 안하면 //n 이런거까지 같이 배열에 담겨서 제외해줬다.
      int index = text.indexOf("\\n");
      text = text.substring(index + 2);
      //이 메서드를 활용하면 이스케이프 문자들을 리터럴로 바꿔준다.
      splitString = text.split(Pattern.quote(delimiter));
    }
    return splitString;
  }

  public String findDelimiter(String text) {
    if (findStart(text) == -1) {
      return null;
    }
    if (findEnd(text) == -1) {
      return null;
    }
    return text.substring(findStart(text) + 2, findEnd(text));
  }

  public int findStart(String text) {
    return text.indexOf("//");
  }

  public int findEnd(String text) {
    return text.indexOf("\\n");
  }
}
