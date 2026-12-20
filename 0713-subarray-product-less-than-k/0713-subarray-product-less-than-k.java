class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int left=0;
        int maxlen=0;
        int sum=1;
        int count=0;
        if(k<=1) return 0;
        for(int right=0;right<nums.length;right++){
            sum*=nums[right];
            while(sum>=k){
                sum/=nums[left];
                left++;
            }
            maxlen=right-left+1;
            count+=maxlen;
        }
        return count;
        
    }
}