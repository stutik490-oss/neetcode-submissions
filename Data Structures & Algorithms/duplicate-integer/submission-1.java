class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int i = 0;
        while (i < nums.length) {
            if (!seen.add(nums[i]))
                return true;
            i++;
        }
        return false;
    }
}