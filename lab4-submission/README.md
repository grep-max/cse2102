# Lab 4: Basic HTTP with Python Flask

A Flask backend (built on the week05 `http` example) with a new endpoint that
receives an integer `inINT` and returns its factors as a list.

- If `inINT` is prime, it returns `[inINT]` (e.g. `13 -> [13]`).
- If `inINT` is not prime, it returns `1` followed by its prime factors
  (e.g. `12 -> [1, 2, 2, 3]`, matching the lab handout).
- `1 -> [1]`. Zero, negatives, and non-integers return HTTP 400 with an `error` message.

## Files

| File | Purpose |
|---|---|
| `FlaskHttpExample.py` | Flask server (week05 base code + the `/factor` endpoint) |
| `factor.py` | Factoring logic (`trial_division` from the handout, plus `factor`) |
| `client.py` | httpx client that calls the running server |
| `test_factor.py` | Unit tests for the factoring logic |
| `test_app.py` | Unit tests for every HTTP endpoint (Flask test client) |
| `requirements.txt` | Python dependencies |
| `DESCRIPTION.md` | Brief description of the work |

## Setup

```bash
python3 -m venv venv
source venv/bin/activate        # Windows: venv\Scripts\activate
pip install -r requirements.txt
```

## Run the server

```bash
python FlaskHttpExample.py
```

The server listens on port 5000. On macOS, port 5000 may be taken by AirPlay
Receiver; use another port with `PORT=5055 python FlaskHttpExample.py`.

## Call the endpoint

Three equivalent ways to ask for the factors of 12:

```bash
curl http://localhost:5000/factor/12
curl "http://localhost:5000/factor?inINT=12"
curl -X POST -H "Content-Type: application/json" -d '{"inINT": 12}' http://localhost:5000/factor
```

Windows:

```
curl.exe -X POST -H "Content-Type: application/json" -d "{\"inINT\": 12}" http://localhost:5000/factor
```

Response:

```json
{"factors": [1, 2, 2, 3], "inINT": 12}
```

Or run the client against the running server (optionally with your own numbers):

```bash
python client.py
python client.py 12 13 360
```

## Run the unit tests

```bash
python -m pytest -v
```

All 40 tests should pass.
