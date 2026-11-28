class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int prevIndex=target-nums[i];
            if(map.containsKey(prevIndex)){
                return new int[]{map.get(prevIndex),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }
}
