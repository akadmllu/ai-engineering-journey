import keyword as kw

words = ["if", "class", "self", "for", "employee", "return", "static", "None"]

for word in words:
    print(f"{word} is keyword: {kw.iskeyword(word)}")