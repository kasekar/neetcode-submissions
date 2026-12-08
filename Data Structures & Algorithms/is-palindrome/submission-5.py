class Solution:
    def isPalindrome(self, s: str) -> bool:
        alpha_string = ""
        for char in s:
            if char.isalnum():
                alpha_string += char.lower()
        if alpha_string == alpha_string[::-1]:
            return True
        else: return False