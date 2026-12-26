class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       HashMap<Integer,Integer> map=new HashMap<>();
       ArrayList<Integer> list=new ArrayList<>();
       for(int i=0;i<bulbs.size();i++){
        if(map.containsKey(bulbs.get(i))){
            int freq=map.get(bulbs.get(i));
            map.put(bulbs.get(i),freq+1);
        }
        else{
            map.put(bulbs.get(i),1);
        }
       } 

       for(int nums:map.keySet()){
        if(map.get(nums)%2!=0){
            list.add(nums);
        }
       }
        Collections.sort(list);
       return list;
       }
    }
