class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];
        for(int i=0;i<n;i++){
            int v = lights[i];
            if(v>0){
                int L = Math.max(0,i-v);
                int R = Math.min(n-1,i+v);
                diff[L]++;
                diff[R+1]--;
            }
        }

        int prefix = 0; ///ye help karta hai jisse hume pata chale ki kaha kaha already
                        ///ujla hai (exisiting bulb se);
                        ///diff vale array ke andar 1 se -1 ke range tak ujla hai
        int ans = 0;
        int t = 0;
        for(int i=0;i<n;i++){
            prefix+=diff[i];
            if(prefix==0 && i>=t){
                ans++;
                t=i+3;
            }
        }
        return ans;
    }
}