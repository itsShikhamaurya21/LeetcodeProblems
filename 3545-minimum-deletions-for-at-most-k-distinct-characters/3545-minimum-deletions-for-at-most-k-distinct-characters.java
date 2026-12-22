class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(map.containsKey(ch)){
                int freq=map.get(ch);
                map.put(ch,freq+1);
            }else{
                map.put(ch,1);
            }
        }
    ArrayList<Integer> list=new ArrayList<>();
    
    for(int num:map.values()){
        list.add(num);
    }
    Collections.sort(list);
    int dis=map.size();
    int remove=dis-k;
    int delete=0;
    for(int i=0;i<remove;i++){
        delete+=list.get(i);
    }
    return delete;
    }

}