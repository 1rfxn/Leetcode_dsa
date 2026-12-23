/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1, ryt = n;
        while(left < ryt)
        {
            int mid = left + (ryt - left) / 2;
            if(isBadVersion(mid))
                ryt = mid;
            else   
                left = mid + 1;
        }
        return left;
    }
}