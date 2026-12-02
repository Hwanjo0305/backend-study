import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class BOJ2164 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Deque<Integer> queue = new ArrayDeque<>();

        // TODO 1. 1부터 n까지 큐에 추가하기
        for(int i = 1 ; i <= n; i++) {
            queue.offerLast(i);
        }

        // TODO 2. 카드가 한 장 남을 때까지 반복하기
        while(queue.size() > 1) {
            // 맨 앞 카드 버리기
            queue.pollFirst();
            // 다음 카드를 맨 뒤로 옮기기
            queue.offerLast(queue.pollFirst());
        }

        // TODO 3. 마지막 남은 카드 출력하기
        System.out.println(queue.peekFirst());
        sc.close();
    }
}