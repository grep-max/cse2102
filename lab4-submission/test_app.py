import pytest

from FlaskHttpExample import app


@pytest.fixture
def client():
  app.config['TESTING'] = True
  with app.test_client() as client:
    yield client


def test_root(client):
  response = client.get('/')
  assert response.status_code == 200
  assert response.get_json() == {'main endpoint': 'Ack'}

def test_greeting(client):
  response = client.get('/greeting', json={'name': 'Alice'})
  assert response.status_code == 200
  assert response.get_json() == {'message': 'Hello Alice'}

def test_submit(client):
  response = client.post('/submit', json={'name': 'Alice', 'address': 'Wonderland'})
  assert response.status_code == 200
  assert response.get_json() == {'message': 'You sent name: Alice and address: Wonderland'}

def test_factor_path_composite(client):
  response = client.get('/factor/12')
  assert response.status_code == 200
  assert response.get_json() == {'inINT': 12, 'factors': [1, 2, 2, 3]}

def test_factor_path_prime(client):
  response = client.get('/factor/13')
  assert response.status_code == 200
  assert response.get_json() == {'inINT': 13, 'factors': [13]}

def test_factor_query_param(client):
  response = client.get('/factor?inINT=360')
  assert response.status_code == 200
  assert response.get_json()['factors'] == [1, 2, 2, 2, 3, 3, 5]

def test_factor_post_json(client):
  response = client.post('/factor', json={'inINT': 12})
  assert response.status_code == 200
  assert response.get_json() == {'inINT': 12, 'factors': [1, 2, 2, 3]}

def test_factor_post_json_prime(client):
  response = client.post('/factor', json={'inINT': 97})
  assert response.status_code == 200
  assert response.get_json()['factors'] == [97]

@pytest.mark.parametrize("url", ['/factor/abc', '/factor/0', '/factor/-4', '/factor?inINT=1.5', '/factor'])
def test_factor_bad_get_input(client, url):
  response = client.get(url)
  assert response.status_code == 400
  assert 'error' in response.get_json()

@pytest.mark.parametrize("body", [{}, {'inINT': 'abc'}, {'inINT': 2.5}, {'inINT': True}, {'inINT': 0}])
def test_factor_bad_post_input(client, body):
  response = client.post('/factor', json=body)
  assert response.status_code == 400
  assert 'error' in response.get_json()
