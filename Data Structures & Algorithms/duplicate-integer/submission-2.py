class Solution:
    def hasDuplicate(self, nums: List[int]) -> bool:
        seen = {}
        for number in nums:
            if seen.get(number) == 1:
                return True
            else:
                seen[number] = 1
        return False