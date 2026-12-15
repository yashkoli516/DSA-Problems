class Solution {
    public int countPrimes(int n) {
        // There are no prime numbers strictly less than 2
        if (n <= 2) {
            return 0;
        }
        
        // false means prime, true means not prime (composite)
        // Using false as default avoids needing Arrays.fill()
        boolean[] isComposite = new boolean[n];
        int count = 0;
        
        for (int i = 2; i < n; i++) {
            if (!isComposite[i]) {
                count++;
                
                // Mark multiples of i starting from i * i
                // Check i <= Math.sqrt(n) or cast to long to prevent integer overflow
                if ((long) i * i < n) {
                    for (int j = i * i; j < n; j += i) {
                        isComposite[j] = true;
                    }
                }
            }
        }
        
        return count;
    }
}
