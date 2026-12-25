class Solution:
    def reverse(self, x: int) -> int:
        ans = 0
        n = abs(x)
        limit = 2147483647 if x >= 0 else 2147483648
        while n > 0:
            rem = n%10

            if ans > limit // 10 or (ans == limit // 10 and rem > limit % 10):
                return 0
                
            ans = ans * 10 + rem
            n = n//10

        if x < 0:
            ans = -ans

        return ans