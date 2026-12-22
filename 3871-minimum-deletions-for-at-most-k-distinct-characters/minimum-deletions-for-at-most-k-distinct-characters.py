class Solution:
    def minDeletion(self, s: str, k: int) -> int:

        freq = {}
        for char in s:
            freq[char] = freq.get(char,0)+1

        sorted_dict = dict(sorted(freq.items(), key=lambda item: item[1]))
        d = len(freq)-k
        if d <= 0:
            return 0

        first_k = list(sorted_dict.values())[:(len(freq)-k)]
        ans = sum(first_k)

        return ans
