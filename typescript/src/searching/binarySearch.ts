/**
 * Binary search on a sorted array.
 *
 * Time: O(log n)   Space: O(1)
 */

/** Returns the index of target in sorted nums, or -1 if it is absent. */
export function binarySearch(nums: readonly number[], target: number): number {
  let lo = 0;
  let hi = nums.length - 1;
  while (lo <= hi) {
    const mid = lo + Math.floor((hi - lo) / 2);
    const value = nums[mid]!;
    if (value === target) return mid;
    if (value < target) {
      lo = mid + 1;
    } else {
      hi = mid - 1;
    }
  }
  return -1;
}
