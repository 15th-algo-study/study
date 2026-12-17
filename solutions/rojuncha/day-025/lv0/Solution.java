class Solution {
    public int[] solution(int[] candies) {
        int size = candies.length;
        int left = 0;
        int right = size - 1;

        int[] answer = new int[size];
        int i = 0;
        while (left <= right) {
            if (candies[left] > candies[right]) {
                answer[i++] = candies[right--];
            } else {
                answer[i++] = candies[left++];
            }
        }
        return answer;
    }
}