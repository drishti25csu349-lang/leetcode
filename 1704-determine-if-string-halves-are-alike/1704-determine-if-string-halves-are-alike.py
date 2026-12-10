class Solution(object):
    def halvesAreAlike(self, s):
        """
        :type s: str
        :rtype: bool
        """
        vowels = set("aeiouAEIOU")
        mid = len(s) // 2
        balance = 0

        for i in range(len(s)):
            if s[i] in vowels:
                if i < mid:
                    balance += 1
                else:
                    balance -=1
        return balance == 0
        