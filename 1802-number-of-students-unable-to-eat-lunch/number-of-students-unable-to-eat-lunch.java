
import java.util.*;

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        Queue<Integer> q = new ArrayDeque<>();
        Stack<Integer> s = new Stack<>();

        for(int i = sandwiches.length - 1; i >= 0; i--) {
            s.push(sandwiches[i]);
        }

        for(int j = 0; j < students.length; j++) {
            q.offer(students[j]);
        }

        int count = 0;

        while(!s.isEmpty() && count < q.size()) {

            if(q.peek() == s.peek()) {
                q.poll();
                s.pop();
                count = 0;
            }
            else {
                int a = q.poll();
                q.offer(a);
                count++;
            }
        }

        return q.size();
    }
}
