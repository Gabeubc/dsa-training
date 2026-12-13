class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int n:nums){
            set.add(n);
        }
        int resLen=0;
        int len=nums.length;
        for(int i=0; i<len; i++){
            int l=0;
            int n=nums[i];
            if(!set.contains(n-1)){
                while(set.contains(n)){
                    n++;
                    l++;
                }
            }
            resLen=resLen<l?l:resLen;
        }
        return resLen;
    }
}
