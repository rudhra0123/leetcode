class Solution {
    public boolean isPrefixString(String s, String[] words)
    {
       int len=s.length();
       int n=words.length,i=0,j=0;
       while(i<len && j<n)
       {
          
          int d=words[j].length();
          d=i+d;
          if(d>len)
          return false;
          String s1=s.substring(i,d);
          String s2=words[j];
          if(!s1.equals(s2))
          return false;
          i=d;
          j++;
       }
       if(i<len)
       return false;
       
       return true; 
    }
}