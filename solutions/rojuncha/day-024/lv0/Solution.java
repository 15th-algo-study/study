class Solution {
    public int[] solution(int[] boxes) {
        int[] answer = new int[boxes.length];

        int oddCount = 0;
        for (int box : boxes) {
            if (box % 2 != 0) oddCount++;
        }

        int oddIdx = oddCount - 1;   // 홀수는 뒤에서 앞으로 채움 (역순)
        int evenIdx = oddCount;      // 짝수는 홀수 구역 다음부터 채움

        for (int box : boxes) {
            if (box % 2 != 0) answer[oddIdx--] = box;
            else answer[evenIdx++] = box;
        }
        return answer;
    }
}