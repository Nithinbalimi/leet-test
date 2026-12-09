class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];
        
        // Populate the allowed replacements: oldChar -> newChar
        for (char[] map : mappings) {
            char oldChar = map[0];
            char newChar = map[1];
            canReplace[oldChar][newChar] = true;
        }
        
        int n = s.length();
        int m = sub.length();
        
        // 2. Try every valid starting index 'i' in string 's'
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;
            
            // 3. Compare each character of 'sub' with the current window in 's'
            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                
                // If they aren't equal AND we cannot replace subChar with sChar, this window fails
                if (sChar != subChar && !canReplace[subChar][sChar]) {
                    isMatch = false;
                    break; // Stop checking this window early
                }
            }
            
            // If all characters matched, we found a valid substring!
            if (isMatch) {
                return true;
            }
        }
        
        return false;
    }
}