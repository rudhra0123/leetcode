class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2)
    {
        int n=arr1.length;
        int[] ans=new int[n];
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int ele:arr1)
        {
            map.put(ele,map.getOrDefault(ele,0)+1);
        }
        int k=0;
        for(int i=0;i<arr2.length;i++)
        {
            int a=map.get(arr2[i]);
            for(int j=0;j<a;j++)
            {
                ans[k]=arr2[i];
                k++;
            }
            map.put(arr2[i],0);
        }
        if(k<n)
        {
            ArrayList<Map.Entry<Integer,Integer>> list=new ArrayList<>(map.entrySet());
            Collections.sort(list,(a,b)->
            {
                return a.getKey().compareTo(b.getKey());
                
            });
            for(Map.Entry<Integer,Integer> ele:list)
            {
                int a=ele.getValue();
                if(a!=0)
                {
                    System.out.println(ele.getKey());
                   for(int i=0;i<a;i++)
                   {
                    ans[k]=ele.getKey();
                    k++;
                   } 
                }
            }
        }
        return ans;
    }
}