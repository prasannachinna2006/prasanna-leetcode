class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        ArrayList<Integer>list=new ArrayList<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(Map.Entry<Integer,Integer>entry:map.entrySet()){
            list.add(entry.getKey());
        }
        list.sort((a,b)->map.get(b)-map.get(a));

        int [] result=new int[k];
        for(int i=0;i<k;i++){
            result[i]=list.get(i);
        }
        return result;
        
    }
}