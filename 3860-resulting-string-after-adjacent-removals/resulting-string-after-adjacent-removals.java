class Solution {
    public String resultingString(String s) {
        char[] arr = s.toCharArray();
        int top = -1; // Points to the top of our simulated stack

        for (int i = 0; i < arr.length; i++) {
            char curr = arr[i];
            if (top >= 0 && isConsecutive(arr[top], curr)) {
                top--; // Pop the top element
            } else {
                arr[++top] = curr; // Push curr onto the top
            }
        }

        // Build the string from index 0 up to top
        return new String(arr, 0, top + 1);
    }

    private boolean isConsecutive(char c1, char c2) {
        int diff = Math.abs(c1 - c2);
        return diff == 1 || diff == 25;
    }
}