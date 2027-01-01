/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // int min=Integer.MAX_VALUE;
        // while(n>0){
        //     boolean bad=isBadVersion(n);
        //     n=n-1;
        //     min=Math.min(min,n);
        //     if(bad==true){
        //         return n;
        //     }
        // }
        // return -1;
        int left=1;
        int right=n;
        while(left<right){
            int mid=left+(right-left)/2;
            if(isBadVersion(mid)){
                right=mid;
            }else{
                left=mid+1;
            }
        }
        return left;
    }
}