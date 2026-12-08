class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hs=new HashMap<>();
        int difference=0;
        for(int i=0;i<nums.length;i++){
            difference=target-nums[i];
            if(hs.containsKey(difference)){
                return new int[]{hs.get(difference),i};
            }
            hs.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
}
