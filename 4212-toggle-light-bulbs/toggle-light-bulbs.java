class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> hash=new HashMap<>();
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++)
        {
            hash.put(bulbs.get(i), hash.getOrDefault(bulbs.get(i), 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : hash.entrySet()) {
            if((entry.getValue()&1)!=0)
            {
                arr.add(entry.getKey());
            }
        }
        Collections.sort(arr);
        return arr;
    }
}