class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        minPrice = 10000000000
        maxProf = 0

        for price in prices:
            minPrice = min(minPrice, price)
            prof = price - minPrice
            maxProf = max(maxProf, prof)

        return maxProf