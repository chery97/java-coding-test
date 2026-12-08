class Solution {
    public double solution(int[] numbers) {
        double answer = 0;
        int numLen = numbers.length;

        int sum = 0;
        for (int i = 0; i < numLen; i++) {
            if (0 <= numbers[i] && numbers[i] <= 1000 && 1 <= numLen && numLen <= 100) {
                sum += numbers[i];
            }
        }
        answer = (double) sum / numLen;
        return answer;
    }
}
