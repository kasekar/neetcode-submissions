class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        diffMap = {} #create a hashmap
        for index, number in enumerate(nums): #loop through the list once
            if number in diffMap: #is the difference in the map?
                return [diffMap[number], index] #if yes, return the index of diff along with the index of our number
            else:
                diff = target - number #get the difference
                diffMap[diff] = index #else add diff to our hashmap
        return