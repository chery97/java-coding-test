class Solution {
    public int solution(int slice, int n) {
        int answer = -1;

        boolean val = (2 <= slice && slice <= 10 && 1 <= n && n <= 100);

        answer = n % slice == 0 ? n / slice : n / slice + 1;
        return answer;
    }
}
