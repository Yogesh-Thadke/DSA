class Solution:
    def secondHighest(self, s: str) -> int:
        first = -1
        second = -1

        for c in s:
            if c.isdigit():
                num = int(c) 
                if num > first:
                    second = first
                    first = num
                elif num < first and num > second:
                    second = num

        return second