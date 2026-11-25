import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.HashMap;
import java.util.Map;

public class BOJ10816 {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        Map<Integer, Integer> map = new HashMap<>();

        StringTokenizer st =
                new StringTokenizer(br.readLine());
        
        // TODO 1. 숫자 n개를 입력받기
        // TODO 2. HashMap에 등장 횟수 저장하기
        for(int i = 0; i < n; i++) {
            int num = Integer.parseInt(st.nextToken());
            map.put(num,map.getOrDefault(num, 0) + 1);
        }

        int m = Integer.parseInt(br.readLine());

        st = new StringTokenizer(br.readLine());

        StringBuilder sb = new StringBuilder();

        // TODO 3. 검색할 숫자 m개 입력받기
        // TODO 4. 각 숫자의 등장 횟수를 sb에 추가하기
        for(int j = 0; j < m; j++) {
            int target = Integer.parseInt(st.nextToken());
            sb.append(map.getOrDefault(target, 0)).append(" ");
        }


        System.out.println(sb.toString());
    }
}
