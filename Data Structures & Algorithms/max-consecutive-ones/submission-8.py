class Solution:
    def findMaxConsecutiveOnes(self, nums: List[int]) -> int:
        max_one_count = 0;
        for i in range(len(nums)):
            if nums[i] == 1:
                j = i
                one_count = 1
                j += 1
                while j < len(nums) and nums[j] == 1:
                    one_count += 1
                    j += 1
                if one_count > max_one_count:
                    max_one_count = one_count
        return max_one_count