class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int i=0;
        while(k>0 && i<nums.length && nums[i]<0){
            nums[i] = (-nums[i]);
            k--;
            i++;
        }
        if(k%2==1){
            Arrays.sort(nums);
            nums[0]=(-nums[0]);
        }
        return Arrays.stream(nums).sum();
    }
}