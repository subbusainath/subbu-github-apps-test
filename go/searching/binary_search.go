// Package searching holds search problems.
package searching

// BinarySearch returns the index of target in sorted nums, or -1 if it is absent.
//
// Time: O(log n)   Space: O(1)
func BinarySearch(nums []int, target int) int {
	lo, hi := 0, len(nums)-1
	for lo <= hi {
		mid := lo + (hi-lo)/2
		switch {
		case nums[mid] == target:
			return mid
		case nums[mid] < target:
			lo = mid + 1
		default:
			hi = mid - 1
		}
	}
	return -1
}
