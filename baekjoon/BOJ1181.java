import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

public class BOJ1181 {

    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        Set<String> set = new HashSet<>();

        // TODO 1. 단어 n개를 입력받아 중복 제거
        for(int i = 0; i < n; i++) {
            String word = br.readLine();
            set.add(word);
        }

        List<String> list = new ArrayList<>(set);

        // TODO 2. 길이가 짧은 순서대로 정렬
        // TODO 3. 길이가 같으면 사전순으로 정렬
        list.sort((a,b) -> {
            if(a.length() == b.length()) {
                return a.compareTo(b);
            } else {
            return a.length() - b.length();
            }
        });


        StringBuilder sb = new StringBuilder();

        // TODO 4. 정렬된 단어를 한 줄씩 출력
        for(int j = 0; j < list.size(); j++) {
            sb.append(list.get(j)).append("\n");
        }


        System.out.print(sb);
    }
}
