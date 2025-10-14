# java-calculator-precourse

## 기능 목록

- [ ] 안내 문구 출력
- [ ] 문자열 입력
- [ ] 커스텀 구분자 유무 판단
- [ ] 구분자 기준 문자열 파싱
- [ ] 결과 출력

### 예외 상황 시나리오

- 커스텀 구분자가 //\n으로 입력될 경우:
    - 예외X, 커스텀 구분자 없는 것으로 판단
- 구분자 길이가 한 글자 이상인 경우:
    - 예외O, IllegalArgumentException 발생시키기
- 연속으로 구분자가 입력된 경우(ex. 1::3):
    - 예외O, IllegalArgumentException 발생시키기