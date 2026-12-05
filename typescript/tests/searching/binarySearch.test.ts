import { describe, expect, it } from "vitest";

import { binarySearch } from "../../src/searching/binarySearch";

describe("binarySearch", () => {
  it.each([
    { nums: [], target: 1, expected: -1 },
    { nums: [5], target: 5, expected: 0 },
    { nums: [5], target: 3, expected: -1 },
    { nums: [1, 3, 5, 7, 9], target: 1, expected: 0 },
    { nums: [1, 3, 5, 7, 9], target: 9, expected: 4 },
    { nums: [1, 3, 5, 7, 9], target: 7, expected: 3 },
    { nums: [1, 3, 5, 7, 9], target: 4, expected: -1 },
  ])("finds $target in $nums -> $expected", ({ nums, target, expected }) => {
    expect(binarySearch(nums, target)).toBe(expected);
  });
});
