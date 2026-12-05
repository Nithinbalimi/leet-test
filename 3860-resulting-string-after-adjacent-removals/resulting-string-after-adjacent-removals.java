class Solution {
    public String resultingString(String s) {
        char[] arr = s.toCharArray();
        int top = -1;

        for (int i = 0; i < arr.length; i++) {
            char curr = arr[i];
            if (top >= 0 && isConsecutive(arr[top], curr)) {
                top--; 
            } else {
                arr[++top] = curr; 
            }
        }

        return new String(arr, 0, top + 1);
    }

    private boolean isConsecutive(char c1, char c2) {
        int diff = Math.abs(c1 - c2);
        return diff == 1 || diff == 25;
    }
}