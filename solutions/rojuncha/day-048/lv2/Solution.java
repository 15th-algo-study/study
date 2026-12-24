import java.util.Arrays;

class Solution {
    public long solution(int[] cards, int k) {
        Arrays.sort(cards);
        for (int i = 0; i < cards.length && k > 0 && cards[i] < 0; i++) {
            cards[i] = -cards[i];
            k--;
        }
        long sum = 0;
        int smallest = Integer.MAX_VALUE;       
        for (int card : cards) {
            sum += card;
            smallest = Math.min(smallest, card);
        }
        if (k % 2 == 1) sum -= 2L * smallest;
        return sum;
    }
}