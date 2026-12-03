import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class BOJ1874 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Deque<Integer> stack = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();
        int next = 1;

    for (int i = 1; i <= n; i++) {
        int target = sc.nextInt();

        while (next<=target) {
            stack.push(next);
            sb.append("+").append("\n");
            next++;
        }

        if (!stack.isEmpty() && (target == stack.peek())) {
            stack.pop();
            sb.append("-").append("\n");
        } else {
            System.out.println("NO");
            sc.close();
            return;
        }
    }

    System.out.print(sb);

        sc.close();
    }
}
