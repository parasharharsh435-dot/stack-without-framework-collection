public class Challenges {

    // 1. Reverse a string
    static String reverseString(String text) {
        Stack s = new Stack();
        for (char c : text.toCharArray()) s.push(c);

        String result = "";
        while (!s.isEmpty()) result += (char) s.pop();
        return result;
    }

    // 2. Palindrome check
    static boolean isPalindrome(String text) {
        Stack s = new Stack();
        for (char c : text.toCharArray()) s.push(c);

        for (char c : text.toCharArray()) {
            if (c != s.pop()) return false;
        }
        return true;
    }

    // 3. Reverse a stack using another stack
    static Stack reverseStack(Stack s) {
        Stack temp = new Stack();
        while (!s.isEmpty()) temp.push(s.pop());
        return temp;
    }

    public static void main(String[] args) {
        System.out.println(reverseString("hello"));      // olleh
        System.out.println(isPalindrome("madam"));       // true
        System.out.println(isPalindrome("hello"));       // false

        Stack s = new Stack();
        for (int i = 1; i <= 5; i++) s.push(i);
        reverseStack(s).display();                       // 1 -> 2 -> 3 -> 4 -> 5

        // 4. Middle element (uses Stack.findMiddle)
        Stack m = new Stack();
        for (int i = 10; i <= 50; i += 10) m.push(i);
        System.out.println("middle: " + m.findMiddle()); // 30
    }
}
