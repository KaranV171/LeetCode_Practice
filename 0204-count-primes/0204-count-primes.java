class Solution {
    public int countPrimes(int n) {

        boolean[] prime = new boolean[n];

        // Initially mark all numbers as prime
        Arrays.fill(prime, true);

        // 0 and 1 are not prime
        if (n > 0) prime[0] = false;
        if (n > 1) prime[1] = false;

        // Sieve of Eratosthenes
        for (int i = 2; i * i < n; i++) {

            if (prime[i]) {

                for (int j = i * i; j < n; j += i) {
                    prime[j] = false;
                }
            }
        }

        // Count prime numbers
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (prime[i]) {
                count++;
            }
        }

        return count;
    }
}