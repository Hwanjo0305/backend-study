import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class BOJ10799 {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    String str = sc.next();

    Deque<Character> stack = new ArrayDeque<>();
    int count = 0;

    for(int i = 0; i < str.length(); i++) {
        if(str.charAt(i) == '(') {
            stack.push('(');
        } else if(str.charAt(i) == ')') {
            if(str.charAt(i-1) == '(') {
                stack.pop();
                count = count + stack.size();
            } else {
                stack.pop();
                count++;
            }
        }
    }
    System.out.println(count);
    sc.close();
    }
}
