"""Binary search on a sorted list.

Time: O(log n)   Space: O(1)
"""


def binary_search(nums: list[int], target: int) -> int:
    """Return the index of target in sorted nums, or -1 if it is absent."""
    lo, hi = 0, len(nums) - 1
    while lo <= hi:
        mid = lo + (hi - lo) // 2
        if nums[mid] == target:
            return mid
        if nums[mid] < target:
            lo = mid + 1
        else:
            hi = mid - 1
    return -1
