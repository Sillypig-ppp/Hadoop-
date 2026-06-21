import random
import string

def random_str(length):
    return ''.join(random.choices(string.ascii_lowercase + string.digits, k=length))

with open('terasort_input.txt', 'w') as f:
    for i in range(100000):  # 10万条 ≈ 10MB
        key = random_str(10)           # 10字节key
        value = random_str(90)          # 90字节value
        f.write(f"{key}\t{value}\n")

print("✅ 已生成 terasort_input.txt (约10MB, 10万条)")
