import requests

url = "http://localhost:8080/api/data/extract"

payload = {
    "type": "json",
    "data": '{ "user": { "name": "Alex", "skills": ["Java", "SQL"] } }',
    "path": "user/skills/[1]"
}

response = requests.post(url, json=payload)

print("Status:", response.status_code)
print("Response:", response.text)