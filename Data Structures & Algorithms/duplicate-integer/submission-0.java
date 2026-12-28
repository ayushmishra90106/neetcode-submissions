class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n= nums.length;
        for(int i=0; i<n; i++){
            if(map.get(nums[i])==null ){
                map.put(nums[i],1);
            }else{
                return true;
            }
        }
        return false;
    }
}