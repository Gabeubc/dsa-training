class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> freqs=new HashMap<>();
        freqs.put(nums[0], 0);
        int l=nums.length;
        for(int i=1; i<l; i++){
            if(freqs.containsKey(target-nums[i])) return new int[]{freqs.get(target-nums[i]), i};
            freqs.put(nums[i], i);
        }
        return new int[2];
    }
}
