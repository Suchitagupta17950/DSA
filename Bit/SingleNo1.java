class Solution {
    public int singleNumber(int[] nums) {
        //your code goes here
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int Key:map.keySet()){
            if(map.get(Key)==1){
                return Key;
            }
        }
        return -1;
    }
}