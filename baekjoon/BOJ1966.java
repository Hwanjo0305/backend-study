import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class BOJ1966 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();

        for (int test = 0; test < t; test++) {

            int n = sc.nextInt();
            int target = sc.nextInt();

            Deque<int[]> queue = new ArrayDeque<>();

            for (int i = 0; i < n; i++) {
                int priority = sc.nextInt();
                queue.offerLast(new int[]{i, priority});
            }

            int count = 0;

            while (!queue.isEmpty()) {

                int[] current = queue.pollFirst();

                boolean hasHigher = false;

                // TODO 1.
                // 큐에 current보다 중요도가 높은
                // 문서가 존재하는지 검사
                for(int[] arr : queue) {
                    if(arr[1] > current[1]) {
                        hasHigher = true;
                        break;
                    }
                }

                if(hasHigher) {
                // TODO 2.
                // 더 높은 중요도의 문서가 있다면
                // current를 맨 뒤로 이동
                    queue.offerLast(current);
                } else {
                // TODO 3.
                // 그렇지 않으면 인쇄 횟수 증가
                    count++;
                    if(current[0] == target) {
                    // TODO 4.
                    // 인쇄한 문서의 index가 m이라면
                    // sb에 count를 추가하고 반복 종료
                        sb.append(count).append("\n");
                        break;
                    }
                }
            }
        }
        System.out.print(sb);
        sc.close();
    }
}