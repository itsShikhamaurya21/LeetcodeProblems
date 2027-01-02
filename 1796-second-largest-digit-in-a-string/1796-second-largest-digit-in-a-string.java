class Solution {
    public int secondHighest(String s) {
        char ch[]=s.toCharArray();
        int arr[]=new int[ch.length];
        Arrays.fill(arr,-1);
        for(int i=0;i<ch.length;i++){
            if(Character.isDigit(ch[i])){
                arr[i]=ch[i]-'0';
            }
        }
        int max=Integer.MIN_VALUE;
        int secmax=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                secmax=max;
                max=arr[i];
            }else if(arr[i]>secmax && arr[i]!=max){
                secmax=arr[i];
            }
        }
        if(secmax<0){
            return -1;
        }

        return secmax;
    }
}