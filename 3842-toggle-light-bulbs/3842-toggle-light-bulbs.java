class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> mp = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int x : bulbs){
            mp.put(x,mp.getOrDefault(x,0)+1);
        }

        for(Map.Entry<Integer,Integer> entry : mp.entrySet()){
            int val = entry.getValue();
            if(val%2!=0){
                list.add(entry.getKey());
            }
        }
        Collections.sort(list);
        return list;
    }
}