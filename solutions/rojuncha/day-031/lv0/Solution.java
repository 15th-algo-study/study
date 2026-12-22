class Solution {
    public int[] solution(long[] numbers) {
        int[] answer = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            answer[i] = lucky(numbers[i]);
        }
        return answer;
    }

    private int lucky(long n) {
        if (n < 10) return (int) n;      
        return lucky(digitSum(n));
    }

    private long digitSum(long n) {
        if (n < 10) return n;            
        return n % 10 + digitSum(n / 10);
    }
}