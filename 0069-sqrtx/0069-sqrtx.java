class Solution {
    public int mySqrt(int x) {
        int ans = 0;
        int low = 0;
        int high = x;
        int mid = (low+high)/2;
        while(low<=high)
        {
            if((long)mid*mid==x)
            {
                return mid;
            }
            else if((long)mid * mid <x)
            {
                ans = mid;
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
            mid = (low+high)/2;
        }
        return ans;
        /*while((long)(ans+1)*(ans+1)<=x)
        {
            ans=ans+1;
        }
        */
       
    }
}