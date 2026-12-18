##
# Factoring helpers for Lab 4
#
# trial_division() is the AI generated example code from the lab handout.
# factor() wraps it to produce the list format the lab asks for:
#   prime n     -> [n]
#   non-prime n -> [1, p1, p2, ...]   e.g. 12 -> [1, 2, 2, 3]
#

def trial_division(n):
  factors = []
  # Handle 2 separately
  while n % 2 == 0:
    factors.append(2)
    n //= 2

  # Check odd numbers up to sqrt(n)
  p = 3
  while p * p <= n:
    while n % p == 0:
      factors.append(p)
      n //= p
    p += 2

  if n > 1:
    factors.append(n)
  return factors


def is_prime(n):
  return n >= 2 and trial_division(n) == [n]


def factor(inINT):
  if not isinstance(inINT, int) or isinstance(inINT, bool):
    raise TypeError("inINT must be an integer")
  if inINT < 1:
    raise ValueError("inINT must be a positive integer")
  if inINT == 1:
    return [1]
  if is_prime(inINT):
    return [inINT]
  return [1] + trial_division(inINT)


if __name__ == '__main__':
  print(trial_division(360))  # [2, 2, 2, 3, 3, 5]
  print(factor(12))           # [1, 2, 2, 3]
  print(factor(13))           # [13]
