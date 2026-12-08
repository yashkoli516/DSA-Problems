class Solution {
    public int subtractProductAndSum(int n) {
        int Sum = 0 ,Pro = 1;
        while(n>0)
        {
            int digit = n % 10;
            Sum = Sum + digit;
            Pro = Pro * digit;
            n = n/10;
        }
        int Result = Pro - Sum;
        return Result;
    }
}