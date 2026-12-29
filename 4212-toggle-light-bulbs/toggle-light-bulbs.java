class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        ArrayList<Integer> result= new ArrayList<>();
        HashSet<Integer> map=new HashSet<>();
        for(int i=0;i<bulbs.size();i++){
            int val=bulbs.get(i);
            if(map.contains(val)){
                map.remove(val);
                result.remove(Integer.valueOf(val));
            }
            else{
                map.add(val);
                result.add(val);
            }
        }
        Collections.sort(result);
        return result;
    }
}