import java.util.*;

class Solution {
    public String getHint(String secret, String guess) {

        int b = 0;
        int c = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        char[] a = secret.toCharArray();
        char[] arr = guess.toCharArray();

        for(int i = 0; i < secret.length(); i++) {
            map.put(a[i], map.getOrDefault(a[i], 0) + 1);
        }

        
        for(int j = 0; j < guess.length(); j++) {

            if(a[j] == arr[j]) {
                b++;
                map.put(a[j], map.get(a[j]) - 1);
            }
        }

        
        for(int j = 0; j < guess.length(); j++) {

            if(a[j] != arr[j] && map.getOrDefault(arr[j], 0) > 0) {
                c++;
                map.put(arr[j], map.get(arr[j]) - 1);
            }
        }

        StringBuilder s = new StringBuilder();

        s.append(b);
        s.append('A');
        s.append(c);
        s.append('B');

        return s.toString();
    }
}