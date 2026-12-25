class Solution {
    public int longestSubarray(int[] nums) {
        int left=0;
        int count=0;
        int k_count=0;
        int maxlen=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]!=1){
                k_count++;

            }
            while(k_count>1){
                if(nums[left]!=1){
                    k_count--;
                }
                left++;
            }
            maxlen=Math.max(maxlen,right-left);
        }
        return maxlen;
        
    }
}