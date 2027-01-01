/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl
{
    public int firstBadVersion(int n)
    {
        boolean ans=true;
        int an=0,low=0,high=n;
        while(ans)
        {
           int mid=low+(high-low)/2;
           if(!isBadVersion(mid))
           {
              if(isBadVersion(mid+1))
              {
                an=mid+1;
                break;
              }
              else
              {
                low=mid+1;
              }
           }
           else
           {
            high=mid-1;
           }
           
        }
        return an;
    }
}