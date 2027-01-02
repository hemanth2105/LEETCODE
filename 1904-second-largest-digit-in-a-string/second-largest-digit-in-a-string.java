class Solution {
    public int secondHighest(String s) {
        HashMap<Integer,Integer> hash=new HashMap<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                int num = ch - '0';
                hash.put(num,hash.getOrDefault(num,0)+1);
            } 

        }
        if (hash.isEmpty()) {
            return -1;
        }
        int max = Collections.max(hash.keySet());
        hash.remove(max);
        if(hash.isEmpty())
        {
            return -1;
        }
        
        int max1 = Collections.max(hash.keySet());
        return max1;
    }
}