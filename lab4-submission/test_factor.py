import pytest

from factor import factor, is_prime, trial_division


def test_trial_division_handout_example():
  assert trial_division(360) == [2, 2, 2, 3, 3, 5]

def test_factor_12_matches_handout():
  assert factor(12) == [1, 2, 2, 3]

@pytest.mark.parametrize("p", [2, 3, 5, 7, 13, 97, 7919])
def test_factor_prime_returns_itself(p):
  assert factor(p) == [p]

@pytest.mark.parametrize("n, expected", [
  (4, [1, 2, 2]),
  (9, [1, 3, 3]),
  (100, [1, 2, 2, 5, 5]),
  (360, [1, 2, 2, 2, 3, 3, 5]),
  (1024, [1] + [2] * 10),
])
def test_factor_composite(n, expected):
  assert factor(n) == expected

def test_factor_one():
  assert factor(1) == [1]

@pytest.mark.parametrize("bad", [0, -5])
def test_factor_rejects_non_positive(bad):
  with pytest.raises(ValueError):
    factor(bad)

@pytest.mark.parametrize("bad", ["12", 12.0, None, True])
def test_factor_rejects_non_int(bad):
  with pytest.raises(TypeError):
    factor(bad)

def test_is_prime():
  assert is_prime(2)
  assert is_prime(97)
  assert not is_prime(1)
  assert not is_prime(12)
