import sys
import requests
from urllib.parse import quote

def main():
    """
    Sends a message to the echo server and prints the response.
    """
    if len(sys.argv) < 2:
        print("Error: No message provided.", file=sys.stderr)
        print("Usage: python clj-echo-client.py <message>", file=sys.stderr)
        sys.exit(1)

    message = sys.argv[1]

    if len(message) > 255:
        print("Error: Message exceeds 255 characters.", file=sys.stderr)
        sys.exit(1)

    try:
        # URL encode the message to handle special characters
        encoded_message = quote(message)
        url = f"http://localhost:8080/echo?message={encoded_message}"

        response = requests.get(url)
        response.raise_for_status()  # Raise an exception for bad status codes

        print(response.text.strip())

    except requests.exceptions.RequestException as e:
        print(f"Error connecting to the server: {e}", file=sys.stderr)
        sys.exit(1)

if __name__ == "__main__":
    main()
