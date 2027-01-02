class Solution {
    public int mySqrt(int x) {
        int low = 0;
        int high = x;
        int given = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (mid <= x / mid || mid == 0) {
                given = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return given;
    }
}
