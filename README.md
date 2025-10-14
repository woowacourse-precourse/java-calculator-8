# java-calculator-precourse
1. StringSplitter 클래스를만든다.
   * 여기서 ### 문자열 객체

1. findStart( )  → // 을 찾아서 위치를 반환한다.
2. findEnd( ) → \\n 을 찾아서 위치를 반환한다
3. findAll( ) → findStart와 end 를 통해서 그 사이에 있는 구분자를 반환한다.
    - 만약 start나 end 가 -1 이면 null 을 반환한다.
    - null 이라 함은 커스텀이 따로 없다는 말이 된다.
4. finalString( )
    - findAll 메서드가 null 이면 쉼표와 세미콜론을 기준으로 나눈다.
    - null 이 아니면 그

### 검증 객체

1. check (List<String> list ) → findString 에서 받은 리스트에 음수나 숫자가 아닌 값이 있다면 예외를 발생시킨다.

### 계산기 객체

1. sum (String 문자열 ) → 문자열에서 받은 숫자들을 다 더해서 반환한다.

---

계산기 객체는 문자열 객체를 갖고있고, 문자열 객체는 검증 객체를 갖고있는다.

흐름도

1. 문자열 객체를 생성, 입력을 받는다
2. 입력을 받았으면 생성자에서 위에 써둔 로직들이 실행된다.
3. 예외가 발생 안했으면 계산기 객체를 만들고 sum( ) 메서드에 문자열을 넣고 실행한다.