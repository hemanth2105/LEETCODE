import java.util.*;

class Solution {
    public List<List<Integer>> largeGroupPositions(String s) {

        List<List<Integer>> list = new ArrayList<>();

        int n = s.length();
        int left = 0;

        for(int right = 1; right <= n; right++) {

            if(right == n || s.charAt(left) != s.charAt(right)) {

                int count = right - left;

                if(count >= 3) {

                    ArrayList<Integer> l = new ArrayList<>();

                    l.add(left);
                    l.add(right - 1);

                    list.add(l);
                }

                left = right;
            }
        }

        return list;
    }
}