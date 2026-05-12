import java.util.Stack;

class validparentheses {

    public boolean isValid(String s) {

        Stack<Character> stack = new Stack<>();

        for(char ch : s.toCharArray()) {

            if(ch == '(' || ch == '{' || ch == '[') {

                stack.push(ch);

            } else {

                if(stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if((ch == ')' && top != '(') ||
                   (ch == '}' && top != '{') ||
                   (ch == ']' && top != '[')) {

                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        validparentheses obj = new validparentheses();

        String s = "()[]{}";

        boolean result = obj.isValid(s);

        System.out.println(result);
    }
}