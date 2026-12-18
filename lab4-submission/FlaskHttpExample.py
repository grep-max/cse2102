import os

from flask import Flask, request, jsonify

from factor import factor


# Define the Flask app
app = Flask(__name__)

def home():
  return "Hello from Flask!"

@app.route('/', methods=['GET'])
def root():
  print(f"Hello at the root")
  return jsonify({'main endpoint':'Ack'})

@app.route('/greeting', methods=['GET'])
def greeting():
  data = request.json
  name = data.get('name')
  return jsonify({'message': f'Hello {name}'})

# Windows> curl.exe -X POST -H "Content-Type: application/json" -d "{\"name\":\"Alice\",\"address\":\"Wonderland\"}" http://localhost:5000/submit
@app.route('/submit', methods=['POST'])
def submit():
  data = request.json
  name = data.get('name')
  address = data.get('address')
  print(f"You entered: Name={name}, Address={address}")
  return jsonify({'message': f'You sent name: {name} and address: {address}'})

##
# Lab 4: factoring endpoint
#
# GET  /factor/12                                      -> {"inINT": 12, "factors": [1, 2, 2, 3]}
# GET  /factor?inINT=12                                -> same
# POST /factor  with JSON body {"inINT": 12}           -> same
#
# curl http://localhost:5000/factor/12
# curl "http://localhost:5000/factor?inINT=12"
# curl -X POST -H "Content-Type: application/json" -d '{"inINT": 12}' http://localhost:5000/factor
@app.route('/factor/<value>', methods=['GET'])
@app.route('/factor', methods=['GET', 'POST'])
def factor_endpoint(value=None):
  if value is None:
    if request.method == 'POST':
      data = request.get_json(silent=True) or {}
      value = data.get('inINT')
    else:
      value = request.args.get('inINT')

  if value is None:
    return jsonify({'error': 'missing inINT'}), 400

  try:
    inINT = int(value)
    if isinstance(value, float) or isinstance(value, bool):
      raise ValueError
  except (TypeError, ValueError):
    return jsonify({'error': f'inINT must be an integer, got {value!r}'}), 400

  try:
    factors = factor(inINT)
  except ValueError as e:
    return jsonify({'error': str(e)}), 400

  print(f"Factored {inINT} -> {factors}")
  return jsonify({'inINT': inINT, 'factors': factors})

if __name__ == '__main__':
  # PORT can be overridden, e.g. on macOS where AirPlay Receiver uses 5000
  app.run(host='0.0.0.0', port=int(os.environ.get('PORT', 5001)), debug=True)
