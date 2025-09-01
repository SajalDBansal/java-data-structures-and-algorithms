import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Stacks {

    public static boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (curr == '(' || curr == '{' || curr == '[') {
                st.push(curr);
            } else {
                if (st.isEmpty()) {
                    return false;
                }

                if ((curr == ')' && st.peek() != '(') ||
                        (curr == '}' && st.peek() != '{') ||
                        (curr == ']' && st.peek() != '[')) {
                    return false;
                } else {
                    st.pop();
                }
            }
        }

        if (st.size() != 0) {
            return false;
        }

        return true;
    }

    Stack<Integer> s;
    Stack<Integer> prefix;

    public Stacks() {
        this.s = new Stack<>();
        this.prefix = new Stack<>();
    }

    public void push(int val) {
        this.s.push(val);
        if (prefix.isEmpty()) {
            prefix.add(val);
        } else {
            prefix.add(Math.min(prefix.peek(), val));
        }
    }

    public void pop() {
        this.s.pop();
        this.prefix.pop();
    }

    public int top() {
        return this.s.peek();
    }

    public int getMin() {
        return prefix.peek();
    }

    public static int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int b = stack.pop();
                int a = stack.pop();
                switch (token) {
                    case "+":
                        stack.push(a + b);
                        break;
                    case "-":
                        stack.push(a - b);
                        break;
                    case "*":
                        stack.push(a * b);
                        break;
                    case "/":
                        stack.push(a / b);
                        break;
                }
            } else {
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }

    public static List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        validParanthesis(n, "", 0, res);
        return res;
    }

    public static void validParanthesis(int n, String curr, int open, List<String> res) {
        if (curr.length() == 2 * n) {
            res.add(curr);
            return;
        }

        if (open < n) {
            validParanthesis(n, curr + '(', open + 1, res);
        }

        if (curr.length() - open < open) {
            validParanthesis(n, curr + ')', open, res);
        }
    }

    public static void main(String[] args) {

        // Valid Paranthesis
        // String s = "]";
        // System.out.println(isValid(s));

        // Min Stack
        // Stacks s = new Stacks();
        // s.push(1);
        // s.push(2);
        // s.push(0);
        // System.out.println(s.getMin()); // return 0
        // s.pop();
        // System.out.println(s.top()); // return 2
        // System.out.println(s.getMin()); // return 1

        // Evaluate Reverse Polish Notation
        // String tokens[] = { "1", "2", "+", "3", "*", "4", "-" };
        // System.out.println(evalRPN(tokens));

        // Generate Parentheses
        int n = 2;
        System.out.println(generateParenthesis(n));

    }
}
