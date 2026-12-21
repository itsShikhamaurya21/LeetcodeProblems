class Solution {
    public double myPow(double x, int n) {
        double pow = 1;
        long N = n;

        if (N == 0) return 1;

        if(N<0){
            // x=1/x;
            N=-N;
        }
        while(N>0){
            if(N%2==1){
                pow=pow*x;
            }
            x=x*x;
            N=N/2;
        }
        if(n<0){
            pow=1/pow;
        }
        return pow;
    }
}