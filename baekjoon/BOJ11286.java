import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.PriorityQueue;

public class BOJ11286 {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b) -> {
                int absA = Math.abs(a);
                int absB = Math.abs(b);
                if(absA==absB) {
                    return Integer.compare(a,b);
                } else {
                    return Integer.compare(absA,absB);
                }
            }
        );

        for (int i = 0; i < N; i++) {

            int x = Integer.parseInt(br.readLine());

            if(x != 0) {
                pq.offer(x);
            } else if(x == 0) {
                if(pq.isEmpty()) {
                    sb.append(0).append("\n");
                } else {
                    sb.append(pq.poll()).append("\n");
                }
            }
        }

        System.out.print(sb);
    }
}
