import java.util.*;

class Solution
{
    public int solution(int []A, int []B)
    {
        // A배열에서 가장 작은 값을 뽑으면 B배열은 가장 큰 값을 뽑아야 함!(먼저 뺏기)
        // 오름차순 정렬해주기(내림차순은 번거로우니까)
        Arrays.sort(A);
        Arrays.sort(B);
        
        int answer = 0;
        
        // A, B 서로 길이 같음!
        int n = A.length;
        
        for (int i = 0; i < n; i++) {
            answer += A[i] * B[n - 1 -i];
        }
        
        return answer;
    }
}