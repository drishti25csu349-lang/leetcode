class Solution(object):
    def reverseWords(self, s):
        """
        :type s: str
        :rtype: str
        """
        words = s.split(" ")
        reverse = []
        for word in words:
            reverse.append(word[::-1])
            
        return" ".join(reverse)
        