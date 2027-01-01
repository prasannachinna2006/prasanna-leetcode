class Solution {
    public boolean checkInclusion(String s1, String s2) {
        char[] a=s1.toCharArray();
        char [] b=s2.toCharArray();
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<a.length;i++){
            map.put(a[i],map.getOrDefault(a[i],0)+1);
        }
        int k=a.length;
        int left=0;
        HashMap<Character,Integer>window=new HashMap<>();
        for(int j=0;j<b.length;j++){
            window.put(b[j],window.getOrDefault(b[j],0)+1);
            while(j-left+1>k){
                window.put(b[left],window.getOrDefault(b[left],0)-1);
                if(window.get(b[left])==0){
                    window.remove(b[left]);
                }
                left++;
            }
            if(window.equals(map)){
                return true;
            }
           
        }
        
        return false;
    }
}