class Solution {
    public int minDeletion(String s, int k)
    {
      HashMap<Character,Integer> map=new HashMap<>();
      for(int i=0;i<s.length();i++)
      {
        map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
      }  
      ArrayList<Map.Entry<Character,Integer>> list=new ArrayList<>(map.entrySet());
      list.sort((a,b)->
      {
        if(!a.getValue().equals(b.getValue()))
        return b.getValue().compareTo(a.getValue());
        return a.getKey().compareTo(b.getKey());
      });
      if(k>=map.size())
      return 0;
      int cnt=0;
      for (int i = k; i < list.size(); i++)
      {
      cnt+= list.get(i).getValue();
      }

      System.out.println(list); 
     return cnt;
    }
}