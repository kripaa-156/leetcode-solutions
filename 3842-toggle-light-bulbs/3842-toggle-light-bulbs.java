class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            int num=bulbs.get(i);
            if(!list.contains(num)){
                list.add(num);
            }
            else{
                list.remove(Integer.valueOf(num));
            }
        }
        Collections.sort(list);
        return list;
    }
}