class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs)
    {
      int n=bulbs.size();
      ArrayList<Integer> ans=new ArrayList<>();
      int[] arr=new int[101];  
      for(int i=0;i<n;i++)
      {
        arr[bulbs.get(i)]++;
      }
      for(int i=0;i<=100;i++)
      {
        if(arr[i]%2!=0)
        {
            ans.add(i);
        }
      }
      Collections.sort(ans);
      return ans;
      
    }
}