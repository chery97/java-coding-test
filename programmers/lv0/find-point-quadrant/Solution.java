class Solution {
    public int solution(int[] dot) {
        if (0 < dot[0] && 0 < dot[1]) return 1;
        if (dot[0] < 0 && 0 < dot[1]) return 2;
        if (dot[0] < 0 && dot[1] < 0) return 3;
        return 4;
    }
}
