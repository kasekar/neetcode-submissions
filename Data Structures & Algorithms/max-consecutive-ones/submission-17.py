class Solution:
    def findMaxConsecutiveOnes(self, nums: List[int]) -> int:
        max_one = 0
        count = 0
        for i in range(len(nums)):
            if nums[i] == 1:
                count += 1
            elif nums[i] == 0:
                if count > max_one:
                    max_one = count
                count = 0
        if count > max_one:
            max_one = count
        return max_one