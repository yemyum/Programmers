class Solution {
    public String solution(String s) {
        StringBuilder sb = new StringBuilder();
        boolean isFirst = true;  // 첫글자인지 여부 확인용
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (c == ' ') {      // c가 공백이면
                sb.append(c);
                isFirst = true;  // 공백이니까 첫글자가 오게 됨(= true)
                
            } else {
                if (isFirst) {   // 첫글자면
                    sb.append(Character.toUpperCase(c)); // 대문자화
                    isFirst = false; // 나머지 글자는 소문자화를 위해 false해주기
                } else {
                    sb.append(Character.toLowerCase(c)); // 소문자화
                }
            }
        }
        
        return sb.toString(); // StringBuilder -> String화 해주기
    }
}