class Solution {
    public String replaceDigits(String s)
    {
       String str="";
       int n=s.length();
       for(int i=0;i<n;i++)
       {
        if(i%2==0)
        {
            str+=s.charAt(i);
        }
        else
        {
            int d=(s.charAt(i)-'0')+((int)s.charAt(i-1));
            
            str+=(char)d;
        }

       } 
       return str;
    }
}