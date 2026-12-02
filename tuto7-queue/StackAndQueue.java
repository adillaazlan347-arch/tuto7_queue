import java.util.*;

public class StackAndQueue {

    
    static String format(Collection<Character> c) {
        StringBuilder sb = new StringBuilder("[ ");
        for (char ch : c) {
            sb.append(ch).append(" ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int t = Integer.parseInt(sc.nextLine().trim());

            for (int i = 0; i < t; i++) {
                String line = sc.nextLine().trim();

                Deque<Character> stack = new ArrayDeque<>();
                Queue<Character> queue = new LinkedList<>();

                for (char ch : line.toCharArray()) {
                    if (Character.isLetter(ch)) {
                        stack.push(ch);                 
                    } else if (ch == '*') {
                        if (!stack.isEmpty()) {         
                            queue.add(stack.pop());
                        }
                    }
                }
                System.out.println(format(stack) + " " + format(queue));
            }
        }
    }
}