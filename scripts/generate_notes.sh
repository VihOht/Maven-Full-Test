#! /usr/bin/bash

host=http://localhost
port=8080
echo "Create multiples notes"
read -p "Number of notes: " n
read -p "Pattern of notes: " pattern

if [ $n -le 0 -o $n -gt 20 ]; then
  echo "Number must be greater than 0 and less or equal to 20"
  exit 1
fi

for ((i = 1; i <= n; i++)); do
  curl -X POST $host:$port/notes \
    -H "Content-Type: application/json" \
    -d "{\"title\": \"$pattern $i\", \"description\": \"content $pattern $i\"}"
done
echo
