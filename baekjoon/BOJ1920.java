import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.HashSet;
import java.util.Set;

public class BOJ1920 {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        Set<Integer> set = new HashSet<>();

        StringTokenizer st =
                new StringTokenizer(br.readLine());

        // TODO 1. 숫자 n개를 HashSet에 저장
        for(int i = 0; i < n; i++) {
            int num = Integer.parseInt(st.nextToken());
            set.add(num);
        }


        int m = Integer.parseInt(br.readLine());

        st = new StringTokenizer(br.readLine());

        StringBuilder sb = new StringBuilder();

        // TODO 2. 검색할 숫자 m개 입력받기
        // TODO 3. 존재하면 1, 존재하지 않으면 0 추가
        for(int i = 0; i < m; i++) {
            int target = Integer.parseInt(st.nextToken());
            if(set.contains(target)) {
                sb.append(1).append("\n");
            } else {
                sb.append(0).append("\n");
            }
        }


        System.out.print(sb);
    }
}
