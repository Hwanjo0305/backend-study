import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;

public class BOJ1021 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        Deque<Integer> queue = new ArrayDeque<>();

        for (int i = 1; i <= n; i++) {
            queue.offerLast(i);
        }

        int count = 0;

        for (int i = 0; i < m; i++) {

            int target = sc.nextInt();
            int index = 0;

            // TODO 1.
            // 향상된 for문을 이용해
            // 목표 숫자의 현재 index 찾기
            for(int num : queue) {
                if(num == target) {
                    break;
                }
                index++;
            }

            int left = index;
            int right = queue.size() - index;

            // TODO 2.
            // left와 right를 비교하여
            // 이동 방향 결정하기
            // TODO 3.
            // 선택한 방향으로 필요한 횟수만큼
            // 이동하고 count 증가시키기
            if(left < right) {
                for(int j = 0; j < left; j++) {
                    queue.offerLast(queue.pollFirst());
                    count++;
                }
            } else {
                for(int j = 0; j < right; j++) {
                    queue.offerFirst(queue.pollLast());
                    count++;
                }
            }

            // TODO 4.
            // 맨 앞에 도착한 목표 숫자 제거하기
            queue.pollFirst();
        }

        System.out.println(count);
        sc.close();
    }
}