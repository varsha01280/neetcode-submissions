class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        boolean flag=false;
        for(int num:nums){
            if(!hs.contains(num)){
                hs.add(num);
            }
            else{
                flag=true;
            }
        }
        return flag;
    }
}