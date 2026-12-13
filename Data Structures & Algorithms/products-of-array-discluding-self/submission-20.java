class Solution {
    public int[] productExceptSelf(int[] nums) {
        int len=nums.length;
        int[] lToR=new int[len+1];
        int[] rToL=new int[len+1];
        int[] res=new int[len];
        lToR[0]=1;
        for(int i=1, j=0; i<len+1; i++, j++){
            lToR[i]=lToR[i-1]*nums[j];
        }
        rToL[len]=1;
        for(int i=len-1; i>=0; i--){
            rToL[i]=rToL[i+1]*nums[i];
        }
        for(int i=0; i<len; i++){
            res[i]=lToR[i]*rToL[i+1];
        }
        return res;
    }
}  
