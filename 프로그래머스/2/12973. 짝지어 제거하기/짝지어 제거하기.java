import java.util.*;

class Solution
{
    public int solution(String s)
    {
        Deque<Character> stack = new ArrayDeque<>();
        
        for (int i = 0; i < s.length(); i ++) {
            char c = s.charAt(i);
            
            // 스택이 비어있지 않으면서 c와 같다면
            if (!stack.isEmpty() && stack.peek() == c) {
                stack.pop();   // 꺼내기(사라짐)
            } else {
                stack.push(c); // 일단 넣어둠!
            }
        }
        
        return stack.isEmpty() ? 1 : 0; // 비어있으면(true) -> 1, 비어있지 않으면(false) -> 0

    }
}