# 자바 코딩테스트 풀이 기록

## IntelliJ IDEA에서 실행

1. 처음에는 IntelliJ에서 `settings.gradle`을 Gradle 프로젝트로 열고 동기화합니다. Gradle JVM은 JDK 21을 선택합니다.
2. `programmers/_template/Main.java`를 열어 `main()` 왼쪽의 ▶를 누르면 콘솔에 `5`가 출력됩니다.

## 새 문제 추가

1. `programmers/_template`을 복사해 난이도 폴더에 넣습니다. 예를 들어 Lv.0은 `programmers/lv0/문제번호-문제이름`, Lv.1은 `programmers/lv1/문제번호-문제이름`에 둡니다.
2. 제출용 코드를 `Solution.java`에 붙여 넣고, `Main.java`의 호출을 문제의 메서드 시그니처와 예제 입력에 맞게 바꿉니다.
3. IntelliJ의 Gradle 창에서 **Sync All Gradle Projects**를 눌러 새 문제 폴더를 가져옵니다.
4. 새 폴더의 `Main.java`에서 `main()` 왼쪽의 ▶를 누릅니다.

프로그래머스에는 `Solution.java`만 제출합니다. 막힌 점은 `NOTE.md`에 한두 줄 적습니다.
