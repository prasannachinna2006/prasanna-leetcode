class Solution {
    public int maxVowels(String s, int k) {
        char[] ch=s.toCharArray();
        int count=0;
        int maxlen=0;
        for(int i=0;i<k;i++){
            if(ch[i]=='a' || ch[i]=='e' || ch[i]=='i' || ch[i]=='o' || ch[i]=='u'){
                count++;
            }
        }
        maxlen=count;
        for(int j=k;j<s.length();j++){
             if(ch[j]=='a' || ch[j]=='e' || ch[j]=='i' || ch[j]=='o' || ch[j]=='u'){
                count++;
            }
            if(ch[j-k]=='a' || ch[j-k]=='e' || ch[j-k]=='i' || ch[j-k]=='o' || ch[j-k]=='u'){
                count--;
            }
            
            maxlen=Math.max(maxlen,count);
        }

        return maxlen;
        
    }
}