class Solution {
    public int countWords(String[] words1, String[] words2)
    {
      HashMap<String,Integer> map1=new HashMap<>();
      HashMap<String,Integer> map2=new HashMap<>(); 
      int cnt=0;
      for(String ele:words1)
      map1.put(ele,map1.getOrDefault(ele,0)+1);
      for(String ele:words2)
      map2.put(ele,map2.getOrDefault(ele,0)+1);
      for(String ele:map1.keySet())
      {
        if((map1.get(ele)==1) && map2.containsKey(ele) && map2.get(ele)==1)
        cnt++;
      }
      return cnt;

    }
}