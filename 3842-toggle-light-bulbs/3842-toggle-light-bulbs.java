class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> li=new ArrayList<>();
        Map<Integer,Integer> hs=new HashMap<>();

        for(int i=0;i<bulbs.size();i++){
            int num=bulbs.get(i);
            if(hs.containsKey(num)){
                hs.remove(num);
            }else{
                hs.put(num,1);
            }
        }

        hs.forEach((key,value)->{
            if(value==1){
                li.add(key);
            }
        });

        Collections.sort(li);

        return li;
    }
}