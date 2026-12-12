class Solution {
    public int mySqrt(int x) {
        long ans = 0;
        long low = 0;
        long high = x;
        long mid = (low+high)/2;
        while(low<=high)
        {
            if(mid*mid==x)
            {
                return (int) mid;
            }
            else if(mid * mid <x)
            {
                ans =(long) mid;
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
            mid = (low+high)/2;
        }
        return (int)ans;
        /*while((long)(ans+1)*(ans+1)<=x)
        {
            ans=ans+1;
        }
        */
       
    }
}