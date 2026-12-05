class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            int len = sb.length();
            
            if (len > 0) {
                char top = sb.charAt(len - 1);
                int diff = Math.abs(curr - top);
                
                // Check if consecutive in circular alphabet ('a'-'z')
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(len - 1); // Pop the top character
                    continue;
                }
            }
            
            sb.append(curr); // Push current character
        }
        
        return sb.toString();
    }
}