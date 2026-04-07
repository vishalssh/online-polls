import requests
import time
import random
from config import JAVA_API_URL, POLL_ENDPOINT, REQUEST_TIMEOUT, RETRY_DELAY, VOTE_INTERVAL

def validate_vote(poll_id, option_id):
    if poll_id <= 0 or option_id <= 0:
        return False
    return True

def send_vote(poll_id, option_id):
    url = JAVA_API_URL + POLL_ENDPOINT.format(poll_id=poll_id, option_id=option_id)

    try:
        response = requests.post(url, timeout=REQUEST_TIMEOUT)

        if response.status_code == 200:
            print(f"✅ Vote sent: Poll {poll_id}, Option {option_id}")
        else:
            print(f"⚠️ Failed with status: {response.status_code}")

    except requests.exceptions.ConnectionError:
        print("🚫 Cannot connect to Java server. Retrying...")
        time.sleep(RETRY_DELAY)

    except Exception as e:
        print("❌ Error:", e)

def worker():
    print("🚀 Python Worker Started...")

    while True:
        poll_id = random.randint(1, 3)
        option_id = random.randint(1, 4)

        if validate_vote(poll_id, option_id):
            send_vote(poll_id, option_id)

        time.sleep(VOTE_INTERVAL)

if __name__ == "__main__":
    worker()