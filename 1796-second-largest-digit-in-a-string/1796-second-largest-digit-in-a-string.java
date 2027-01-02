class Solution {
    public int secondHighest(String s) {
        int second = -1;
        int maxnum = -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int n = ch-'0';
                if(n>maxnum){
                    second = maxnum;
                    maxnum = n;
                }
                else if(n < maxnum && n>second){
                    second = n;
                }
            }
        }
        return second;
        
    }
}