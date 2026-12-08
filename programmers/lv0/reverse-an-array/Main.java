import java.util.Arrays;

class Main {
    public static void main(String[] args) {
        int answer[] = new Solution().solution(new int[]{1, 2, 3, 4, 5});
        int answer2[] = new Solution().solution(new int[]{1, 1, 1, 1, 1, 2});
        int answer3[] = new Solution().solution(new int[]{1, 0, 1, 1, 1, 3, 5});
        System.out.println(Arrays.toString(answer));
        System.out.println(Arrays.toString(answer2));
        System.out.println(Arrays.toString(answer3));

    }
}
