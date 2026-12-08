import java.time.LocalDate;

class Solution {
    public int solution(int age) {
        int answer = 0;

        LocalDate localDate = LocalDate.of(2023, 1, 1);
        int year = localDate.getYear();

        answer = year - age;
        return answer;
    }
}
