class Solution {
    public List<String> summaryRanges(int[] nums) {
        ArrayList<String> list=new ArrayList<>();
        for(int i=0,j=0;j<nums.length;j++){
            if(j+1==nums.length || nums[j+1]!=nums[j]+1){
                if(i==j){
                    list.add(String.valueOf(nums[i]));
                }
                else{
                    list.add(nums[i] + "->" + nums[j]);
                }
                i=j+1;
            }
        }
        return list;
        
    }
}