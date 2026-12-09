class Solution {
    public int solution(int[] numbers) {
        /*
        int answer = 0;
        int max = numbers[0];
        int secondMax = numbers[1];

        if (numbers.length == 2) {
            max = Math.max(max, secondMax);
        } else {
            for (int i = 0; i < numbers.length; i++) {
                if (i > max) {
                    secondMax = max;
                    max = i;
                } else if (i > secondMax) {
                    secondMax = i;
                }
            }
        }

        answer = max * secondMax;
        return answer;
         */
        int max = Math.max(numbers[0], numbers[1]);
        int secondMax = Math.min(numbers[0], numbers[1]);

        for (int i = 2; i < numbers.length; i++) {
            int num = numbers[i];
            if (num > max) {
                secondMax = max;
                max = num;
            } else if (num > secondMax) {
                secondMax = num;
            }
        }

        return max * secondMax;
    }
}
