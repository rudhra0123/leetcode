class Solution {
    public int countVowelSubstrings(String word)
    {
       int cnt=0;
       String vol="aeiou";
       char[] arr=vol.toCharArray();
       for(int i=0;i<word.length();i++)
       {
       HashMap<Character,Integer> map=new HashMap<>();
        for(int j=i;j<word.length();j++)
        {
          char ch=word.charAt(j);
          map.put(ch,map.getOrDefault(ch,0)+1);
          if(map.size()==5)
          {
            if(map.containsKey('a') && map.containsKey('e') &&  map.containsKey('i') && map.containsKey('o') && map.containsKey('u'))
            {
                cnt++;
            }
          }
        }
       } 
       return cnt;  
    }
}