class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int actualSum=n*(n+1)/2;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+nums[i];
        }
        int missing=actualSum-sum;
        return missing;

        // cyclic sort
        // int n=nums.length;
        // int i=0;
        // while(i<nums.length){
        //     if(nums[i]==i || nums[i]==n) i++;
        //     else{
        //         int idx=nums[i];
        //         int temp=nums[i];
        //         nums[i]=nums[idx];
        //         nums[idx]=temp;
        //     }
        // }
        // for(i=0;i<nums.length;i++){
        //     if(nums[i]!=i) return i;
        // }
        // return n;
    }
}