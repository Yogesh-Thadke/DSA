class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        
        freq = Counter(bulbs)
        ans = []
        for b in bulbs:
            if freq[b]%2==1 and b not in ans:
                ans.append(b)
        
        ans.sort()

        return ans