class Solution {
    public int countOdds(int low, int high) {
        int a = (high+1)/2;
        int b = low /2;
        return a-b;

       /* int n = high - low;
        int result = Math.ceilDiv(n, 2);
        if(low%2!=0 && high%2!=0){
            return result+1;
        }
        return result;
        
        */
    }
}      
