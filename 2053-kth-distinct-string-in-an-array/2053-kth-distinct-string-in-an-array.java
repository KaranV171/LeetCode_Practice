class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> mp = new LinkedHashMap<>();
        for(String x : arr){
            mp.put(x,mp.getOrDefault(x,0)+1);
        }
        for (String x : mp.keySet()){
            if(mp.get(x)==1){
                k--;
                if(k == 0) {
                    return x;
                }
            }
            
        }
        return "";
    }
}