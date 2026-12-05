
class Solution {
    public int mySqrt(int x) {

        if(x < 2) {
            return x;
        }

        int low = 0;
        int high = x;

        while(low <= high) {

            int mid = low + (high - low) / 2;

            long b = (long) mid * mid;

            if(b == x) {
                return mid;
            }
            else if(b > x) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return high;
    }
}
