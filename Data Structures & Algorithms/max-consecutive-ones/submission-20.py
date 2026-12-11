class Solution:
    def findMaxConsecutiveOnes(self, nums: List[int]) -> int:
        count = 0
        max_one = 0
        for num in nums:
            if num == 0:
                count = 0
            if num == 1:
                count += 1
            max_one = max(count, max_one)
        return max_one