class Solution {
    public int solution(int n, int k) {
        int answer = 0;

        int service = n / 10;
        int totalDrinkCnt = k - service;
        answer = (n * 12000) + (totalDrinkCnt * 2000);

        return answer;
    }
}
