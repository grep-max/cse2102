import os
import sys

import httpx

# Start the server first:  python FlaskHttpExample.py
# Then:                    python client.py [inINT ...]

url = f"http://localhost:{os.environ.get('PORT', 5001)}/"

response = httpx.get(url)
print(response.status_code)
print(response.text)

numbers = [int(n) for n in sys.argv[1:]] or [12, 13, 360, 97]

for n in numbers:
  # GET with the integer in the path
  response = httpx.get(url + f"factor/{n}")
  print(f"GET  /factor/{n} -> {response.status_code} {response.json()}")

  # POST with the integer in a JSON body
  response = httpx.post(url + "factor", json={"inINT": n})
  print(f"POST /factor {{'inINT': {n}}} -> {response.status_code} {response.json()}")
