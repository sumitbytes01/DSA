package atoz.beginnersproblem.basicstrings.substring;

import java.util.ArrayList;
import java.util.List;

public class CountSubstrings {
    static void main() {
        String str = "aabb";
        List<String> result = new ArrayList<>();
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            int odd = 0;
            int[] arr = new int[10];
            for (int j = i; j < str.length(); j++) {
                int idx = str.charAt(j) - 'a';
                arr[idx]++;
                if(arr[idx] %2 == 0)
                    odd--;
                else odd++;
                if(odd<=1){
                    count++;
                    result.add(str.substring(i, j+1));
                }
            }
        }
        System.out.println(count);
        result.stream().forEach(System.out::println);

        // formula n*(n+1)/2
        int n = str.length();
        int subStringCount = n * (n + 1) / 2;
        System.out.println(subStringCount);

    }
}
