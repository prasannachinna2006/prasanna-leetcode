class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int t_sum=0;
        int n=cardPoints.length;
        for(int i=0;i<n;i++){
            t_sum+=cardPoints[i];
        }
        int key=n-k;
        int sum=0;
        for(int j=0;j<key;j++){
            sum+=cardPoints[j];
        }
        int maxlen=sum;
        for(int x=key;x<n;x++){
            sum+=cardPoints[x];
            sum-=cardPoints[x-key];
            maxlen=Math.min(maxlen,sum);

        }
        return t_sum-maxlen;
    }
}