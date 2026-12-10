class Solution(object):
    def kidsWithCandies(self, candies, extraCandies):
        ma=max(candies)
        l=[]

        for i in range(len(candies)):
            if candies[i]+extraCandies >=ma:
                l.append(True)
            else:
                l.append(False)
        return l