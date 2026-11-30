class Solution:
    def discountPrices(self, sentence: str, discount: int) -> str:
        res = ""
        sentence = sentence.split()
        for w in sentence:
            if(w[0]=='$' and w[1:].isdigit()):
                fah = float(w[1:])*((100.0-discount)/100)
                res += '$' + f"{fah:.2f}" + " "
            else:
                res += w + ' '
                continue
        return res[:-1]
                