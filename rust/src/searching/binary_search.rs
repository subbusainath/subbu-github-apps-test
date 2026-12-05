//! Binary search on a sorted slice.
//!
//! Time: O(log n)   Space: O(1)

/// Returns the index of `target` in sorted `nums`, or `None` if it is absent.
pub fn binary_search(nums: &[i32], target: i32) -> Option<usize> {
    // Half-open range [lo, hi) avoids underflow on usize.
    let (mut lo, mut hi) = (0, nums.len());
    while lo < hi {
        let mid = lo + (hi - lo) / 2;
        match nums[mid].cmp(&target) {
            std::cmp::Ordering::Equal => return Some(mid),
            std::cmp::Ordering::Less => lo = mid + 1,
            std::cmp::Ordering::Greater => hi = mid,
        }
    }
    None
}

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn empty_slice() {
        assert_eq!(binary_search(&[], 1), None);
    }

    #[test]
    fn single_element() {
        assert_eq!(binary_search(&[5], 5), Some(0));
        assert_eq!(binary_search(&[5], 3), None);
    }

    #[test]
    fn finds_first_middle_and_last() {
        let nums = [1, 3, 5, 7, 9];
        assert_eq!(binary_search(&nums, 1), Some(0));
        assert_eq!(binary_search(&nums, 7), Some(3));
        assert_eq!(binary_search(&nums, 9), Some(4));
    }

    #[test]
    fn missing_target() {
        assert_eq!(binary_search(&[1, 3, 5, 7, 9], 4), None);
    }
}
