import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class BOJ11866 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        Deque<Integer> queue = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        // TODO 1. 1부터 n까지 큐에 추가
        for(int i = 1; i <= n; i++) {
            queue.offerLast(i);
        }
        sb.append("<");

        // TODO 2. 큐가 빌 때까지 반복
        while(!queue.isEmpty()) {
            // K-1번 맨 앞의 사람을 맨 뒤로 이동
            for(int i = 0; i < k - 1; i++) {
                queue.offerLast(queue.pollFirst());
            }
            // K번째 사람을 제거하고 sb에 추가
            sb.append(queue.pollFirst());
            // 필요한 경우 쉼표와 공백 추가
            if(!queue.isEmpty()) {
                sb.append(", ");
            }   
        }
        sb.append(">");

        System.out.println(sb);
        sc.close();
    }
}