class Solution {
    public int[] solution(int money) {
        int coffee = 5500;

        int cups = money / coffee;
        int change = money % coffee;

        return new int[]{cups, change};
    }
}
