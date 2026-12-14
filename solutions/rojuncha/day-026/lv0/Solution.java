class Solution {
    public int solution(int n, int k) {
        int answer = 0;

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                
                if((i*j)%k == 0){
                    answer++;
                }
            }
        }
        return answer;
    }
}
