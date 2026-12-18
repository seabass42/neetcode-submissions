class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> stack = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '*') {
                stack2.push(i);
            } else if (s.charAt(i) == '(') {
                stack.push(i);
            } else { // ')' character
                if (stack.isEmpty()) {
                    if (stack2.isEmpty()) return false;
                    else {
                        stack2.pop();
                    }
                } else {
                    stack.pop();
                }
            }


        }

        while (!stack.isEmpty()) {
            int currOpen = stack.pop();
            if (stack2.isEmpty() || stack2.peek() < currOpen) return false;

            stack2.pop();
        }

        return true;

    }
}
