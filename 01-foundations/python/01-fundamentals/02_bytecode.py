import dis

def greet(name):
    return f"hello, {name}!"

dis.dis(greet)