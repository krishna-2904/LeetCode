/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        long l = 1;
        long r = n;
        long mid = (l+r)/2;
        int curr = n;
        while(l<=r){
            mid = (l+r)/2;
            if(isBadVersion((int)mid)==true){
                curr = (int)mid;
                r = mid-1;
            }
            else
                l = mid + 1;
        }
        return curr;
    }
}