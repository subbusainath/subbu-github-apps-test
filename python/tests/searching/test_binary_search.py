import pytest

from dsa.searching.binary_search import binary_search


@pytest.mark.parametrize(
    "nums, target, expected",
    [
        ([], 1, -1),
        ([5], 5, 0),
        ([5], 3, -1),
        ([1, 3, 5, 7, 9], 1, 0),
        ([1, 3, 5, 7, 9], 9, 4),
        ([1, 3, 5, 7, 9], 7, 3),
        ([1, 3, 5, 7, 9], 4, -1),
    ],
)
def test_binary_search(nums, target, expected):
    assert binary_search(nums, target) == expected
