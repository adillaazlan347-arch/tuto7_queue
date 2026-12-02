import java.util.*;

public class PalindromePhrase {

    static boolean isPalindrome(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Queue<Character> queue = new LinkedList<>();

        for (char ch : s.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {      
                char c = Character.toLowerCase(ch);   
                stack.push(c);
                queue.add(c);
            }
        }

        while (!stack.isEmpty()) {
            char fromStack = stack.pop();   
            char fromQueue = queue.remove(); 
            if (fromStack != fromQueue) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine().trim());
            for (int i = 0; i < t; i++) {
                String line = sc.nextLine();
                System.out.println(isPalindrome(line) ? "Yes" : "No");
            }
        }
    }
}