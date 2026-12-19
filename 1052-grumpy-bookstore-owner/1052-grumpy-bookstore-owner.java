class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int sum=0;
        for(int i=0;i<customers.length;i++){
            if(grumpy[i]==0){
                sum+=customers[i];
            }
        }
        int maxlen=0;
        int d_sum=0;
        for(int j=0;j<minutes;j++){
            if(grumpy[j]==1){
                d_sum+=customers[j];
            }
        }
        maxlen=d_sum;
        for(int x=minutes;x<customers.length;x++){
            if(grumpy[x]==1){
                d_sum+=customers[x];
            }
            if(grumpy[x-minutes]==1){
                d_sum-=customers[x-minutes];
            }
            maxlen=Math.max(maxlen,d_sum);
        }
        return sum+maxlen;
    }
}