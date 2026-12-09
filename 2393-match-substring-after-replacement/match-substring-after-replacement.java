class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        
        for (char[] map : mappings) {
            char oldChar = map[0];
            char newChar = map[1];
            canReplace[oldChar][newChar] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;
            
            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
           
                if (sChar != subChar && !canReplace[subChar][sChar]) {
                    isMatch = false;
                    break; 
                }
            }
            if (isMatch) {
                return true;
            }
        } 
        return false;
    }
}