# leetcode-solution
my LeetCode solution in java

## 560. Subarray Sum Equals K

**Question:** Given an array `nums` and an integer `k`, return the total number of continuous subarrays whose sum equals `k`.

**Solution:** Store prefix sums and their frequencies in a HashMap. For each prefix, check how many times `prefix - k` has occurred before, that count is added to the answer.

**Code:** [SubarraySumEqualsK.java](./SubarraySumEqualsK.java)

**Input:** `[1, 1, 1] , K = 2`
**Output:** `2`
