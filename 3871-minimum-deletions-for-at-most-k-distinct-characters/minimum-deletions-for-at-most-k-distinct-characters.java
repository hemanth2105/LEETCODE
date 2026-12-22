class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hash=new HashMap<>();
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=0;i<s.length();i++)
        {
            hash.put(s.charAt(i), hash.getOrDefault(s.charAt(i), 0) + 1);
        }
        
        for (Map.Entry<Character, Integer> entry : hash.entrySet()) {
            arr.add(entry.getValue());
        }
        Collections.sort(arr);
        int d=arr.size()-k;
        if(d<=0)
        {
            return 0;
        }
        int deletions = 0;

        for (int i = 0; i < d; i++) {
            deletions += arr.get(i);
        }

        return deletions;
    }
}