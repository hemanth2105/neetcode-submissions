
class Solution {
    public boolean isHappy(int n) {

        HashSet<Integer> hash = new HashSet<>();

        while (n != 1) {

            if (hash.contains(n)) {
                return false;
            }

            hash.add(n);

            int sum = 0;

            while (n > 0) {
                int rem = n % 10;
                sum += rem * rem;
                n = n / 10;
            }

            n = sum;
        }

        return true;
    }
}
