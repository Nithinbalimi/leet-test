class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String prefix ="";
        
        for (String word : words) {
            prefix+=word;
            
            if (prefix.length() == s.length()) {
                return prefix.equals(s);
            }
            if (prefix.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}