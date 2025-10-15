# java-calculator-precourse

### 📚 목표

- 입력한 문자열에서 숫자를 추출하여 더하는 계산기를 구현한다.
- 쉼표(,) 또는 콜론(:)을 구분자로 가지는 문자열을 전달하는 경우 구분자를 기준으로 분리한 각 숫자의 합을 반환한다.
    - 예: "" => 0, "1,2" => 3, "1,2,3" => 6, "1,2:3" => 6
- 앞의 기본 구분자(쉼표, 콜론) 외에 커스텀 구분자를 지정할 수 있다. 커스텀 구분자는 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 문자를 커스텀 구분자로 사용한다.
    - 예를 들어 "//;\n1;2;3"과 같이 값을 입력할 경우 커스텀 구분자는 세미콜론(;)이며, 결과 값은 6이 반환되어야 한다.
- 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시킨 후 애플리케이션은 종료되어야 한다.

### ⌨️ 입력

- 구분자와 양수로 구성된 문자열

### 🖨️ 출력

- 덧셈 결과

### 📝 실행결과 예시

```
덧셈할 문자열을 입력해 주세요.
"1,2:3"
결과 : 6
```

---

### 💻 구현 내용


| 구현 기능 | 상태 |
| --- | --- |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |
|  | ☐ |

---

### ✅ 제출 전 체크리스트

| 단계 | 할 일 | 세부 내용 | 상태 |
| --- | --- | --- | --- |
| 1 | **Fork** | 우아한테크코스(woowacourse) 저장소를 내 계정으로 Fork | ☐ |
| 2 | **Clone** | 터미널에서 `git clone <https://github.com/{본인아이디}/{저장소명}.git`> 실행 후 폴더 이동 | ☐ |
| 3 | **브랜치 생성** | `git checkout -b {본인아이디}` 명령어로 작업 브랜치 생성 | ☐ |
| 4 | **IDE 가져오기** | IntelliJ 또는 VS Code로 clone한 프로젝트 열기 | ☐ |
| 5 | **요구사항 분석** | README 및 미션 요구사항 숙지, 기능 목록 작성 | ☐ |
| 6 | **기능 구현** | 단계별로 기능 구현 및 테스트 작성 | ☐ |
| 7 | **로컬 테스트** | 백엔드: `./gradlew test` / 프론트: `npm test` | ☐ |
| 8 | **Commit** | `git add .` → `git commit -m "feat: ~"` 로 변경사항 반영 | ☐ |
| 9 | **Push** | `git push origin {본인아이디}` 로 원격 저장소에 업로드 | ☐ |
| 10 | **Pull Request(PR)** | 제목 `[미션명] 이름 미션 제출합니다.` 형식으로 PR 생성 | ☐ |
| 11 | **지원 플랫폼 제출** | [apply.techcourse.co.kr](https://apply.techcourse.co.kr/) 에서 GitHub ID, PR 주소, 소감 입력 | ☐ |
| 12 | **예제 테스트 실행** | 제출 후 예제 테스트 실행 버튼 클릭 (3~5분 소요) | ☐ |
| 13 | **결과 확인** | 테스트 결과 확인 (성공/실패/빌드 오류) | ☐ |
| 14 | **수정 & 재제출(필요 시)** | 실패 시 코드 수정 후 다시 PR + 지원 플랫폼 재제출 | ☐ |
| 15 | **최종 점검** | PR 내용, 코드 구조, README 정리, 커밋 메시지 확인 | ☐ |

### ✅ 코드 리뷰 체크리스트

| 항목 | 왜? (의도) | 어떻게 지키나 | 자동화/검증 | 체크 |
| --- | --- | --- | --- | --- |
| Google Java Style 준수 | 일관된 포맷·이름 규칙 | 링크 문서 기준으로 포맷/명명 | IntelliJ Google Style, Checkstyle google_checks.xml | ☐ |
| IDE Formatting 적용 | 리뷰 비용↓, 머지 충돌↓ | 저장 시 자동 포맷 | IntelliJ “Reformat on Save”, EditorConfig | ☐ |
| 한 메서드 1단계 들여쓰기 | 복잡도↓, 가독성↑ | early return, guard clause, 메서드 추출 | PMD CyclomaticComplexity, MethodLength 경고 | ☐ |
| else 금지 | 중첩↓, 의도 명확 | guard clause로 조기 반환 | PMD “UnnecessaryElse” 유사, 리뷰 룰 | ☐ |
| 원시값/문자열 포장 | 의미·검증·불변성 부여 | Value Object 생성 (e.g., Email, Money) | 정규식/팩토리에서 유효성 검사, 불변 클래스 | ☐ |
| 일급 콜렉션 적용 | 컬렉션 조작 규칙 캡슐화 | `class Orders { List<Order> ... }` | 불변 노출, 변경은 메서드로만 | ☐ |
| 인스턴스 변수 ≤ 2~3 | 결합도↓, 응집도↑ | 값 객체·컴포지션으로 분리 | PMD FieldCount, 리뷰 체크 | ☐ |
| (핵심 도메인) getter/setter 없음 | 상태 대신 행위 중심 | “계산/검증” 메서드 제공 | DTO만 접근자 허용(계층 경계) | ☐ |
| 메서드 인자 ≤ 3(최대 4) | 인지부하↓ | Parameter Object/Builder 도입 | Checkstyle ParameterNumber | ☐ |
| 한 줄 점(.) 1개 | Law of Demeter | 체이닝 분해, 질의 대신 명령 | PMD LawOfDemeter(권고), 리팩토링 리뷰 | ☐ |
| 메서드 단일 책임 | 테스트 용이 | 메서드 추출(Extract Method) | PMD NPath/CyclomaticComplexity | ☐ |
| 클래스 작게 유지 | 변경 영향↓ | 모듈·패키지 분리, 응집 기준 리팩토링 | ClassDataAbstractionCoupling(경고) | ☐ |

---

## 🤔 회고

### 어려웠던 점

### 잘한 점

### 개선할 점