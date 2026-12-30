class Solution {
    //using stack
    public boolean isPalindrome(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder filtered = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                char lower = Character.toLowerCase(c);
                filtered.append(lower);
                stack.push(lower);
            }
        }

        for (int i = 0; i < filtered.length(); i++) {
            if (filtered.charAt(i) != stack.pop()) {
                return false;
            }
        }

        return true;
    }
}