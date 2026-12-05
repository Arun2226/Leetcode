class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> list = new ArrayList<>();
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=0;i<n;i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            for(int j=i+1;j<n;){
                int q=j+1,p=n-1;
                while(q<p){
                    long sum= (long)nums[i]+(long)nums[j]+(long)nums[q]+(long)nums[p];
                    if(sum<target){
                        q++;
                    }else if(sum>target){
                        p--;
                    }else{
                        list.add(Arrays.asList(nums[i],nums[j],nums[q],nums[p]));
                        p--;
                        q++;
                        while(q<p && nums[q]==nums[q-1]) q++;
                    }
                }
                j++;
                while(j<n && nums[j]==nums[j-1]) j++;
            }
        }
        return list;
    }
}