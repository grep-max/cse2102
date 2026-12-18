# Lab 4: Description

I started from the week05 `http` code (`FlaskHttpExample.py`), which already had a
root endpoint (`/`), a `/greeting` GET endpoint and a `/submit` POST endpoint. I kept
those and added a `/factor` backend endpoint that receives an integer `inINT` and
returns its factors as a JSON list.

**Factoring logic (`factor.py`).** I used the trial-division function from the lab
handout, which returns the prime factors of a number (e.g. `360 -> [2, 2, 2, 3, 3, 5]`).
I wrapped it in a `factor(inINT)` function that matches the lab's required output:
a prime returns `[inINT]`, and a non-prime returns `1` followed by its prime factors,
so `12 -> [1, 2, 2, 3]` as in the handout. `1` returns `[1]`. Zero, negative numbers
and non-integers raise an error. Keeping this logic in its own module lets it be
tested without starting a web server.

**Endpoint (`FlaskHttpExample.py`).** The endpoint accepts `inINT` three ways, to
practice different parts of an HTTP request: in the URL path (`GET /factor/12`), as a
query parameter (`GET /factor?inINT=12`), and in a JSON request body
(`POST /factor` with `{"inINT": 12}`). It responds with `{"inINT": 12, "factors": [1, 2, 2, 3]}`
and status 200. Missing or invalid input gets status 400 and an `error` message
instead of a server crash.

**Client (`client.py`).** I updated the httpx client to call the local server and
print the GET and POST results for several numbers.

**Tests.** `test_factor.py` unit-tests the factoring function (the handout examples,
primes, composites, powers of two, 1, and invalid input). `test_app.py` uses Flask's
test client to test every endpoint, including the original `/`, `/greeting` and
`/submit`, and the error cases for `/factor`. All 40 tests pass with `python -m pytest -v`.
I also ran the server and client together to confirm the endpoint works over real HTTP.
