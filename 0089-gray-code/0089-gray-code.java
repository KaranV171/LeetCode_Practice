class Solution {
    public List<Integer> grayCode(int n) {
        int total = 1<<n;
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<total;i++){
            int ans = i ^(i>>1);
            list.add(ans);
        }
        return list;
    }
}