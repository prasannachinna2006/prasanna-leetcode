class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        char[] a=s.toCharArray();
        char [] b=p.toCharArray();
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<b.length;i++){
            map.put(b[i],map.getOrDefault(b[i],0)+1);
        }
        HashMap<Character,Integer>window=new HashMap<>();
        int left=0;
        int k=b.length;
        ArrayList<Integer>list=new ArrayList<>();
        for(int j=0;j<a.length;j++){
            window.put(a[j],window.getOrDefault(a[j],0)+1);
            while(j-left+1>k){
                window.put(a[left],window.get(a[left])-1);
                if(window.get(a[left])==0){
                    window.remove(a[left]);
                }
                left++;

            }
            if(window.equals(map)){
                    list.add(left);
           }
        }
        return list;
        
    }
}