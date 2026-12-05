package dsa.searching;

/**
 * Binary search on a sorted array.
 *
 * <p>Time: O(log n) Space: O(1)
 */
public final class BinarySearch {
    private BinarySearch() {}

    /** Returns the index of target in sorted nums, or -1 if it is absent. */
    public static int search(int[] nums, int target) {
        int lo = 0;
        int hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return -1;
    }
}
