import java.util.*;

class Solution {
    public int solution(int[] weights) {
        Arrays.sort(weights);  
        int lengths = weights.length;
        int answer = weights[0] + weights[lengths-1];
        
        for(int i=1; i<lengths;i++){
          int num = weights[i] + weights[lengths-i-1];
          if(num>answer){
            answer = num;
          }
        }
        return answer;
    }
}
