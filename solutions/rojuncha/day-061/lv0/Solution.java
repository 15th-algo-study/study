class Solution {
    public int solution(int[] numbers) {
        int answer = 0;

        for(int number : numbers){
            String num = String.valueOf(number);
            answer += num.length();
        }
        return answer;
    }
}
