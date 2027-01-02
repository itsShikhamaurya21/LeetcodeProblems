class Solution {
    public int secondHighest(String s) {
        char ch[]=s.toCharArray();
        int max=-1;
        int secmax=-1;
        for(int i=0;i<ch.length;i++){
            if(Character.isDigit(ch[i])){
                int num=ch[i]-'0';
            
            if(num>max){
                secmax=max;
                max=num;
            }else if(num>secmax && num!=max){
                secmax=num;
            }
            }
        }
       
        return secmax;
    }
}