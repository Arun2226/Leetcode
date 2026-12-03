class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        HashMap <Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            int first=nums[i];
            int sec=target-first;
            if(map.containsKey(sec)){
                return new int[]{map.get(sec),i};
            }else{
                map.put(first,i);
            }
        }
        return new int[]{-1,-1};
    }
}