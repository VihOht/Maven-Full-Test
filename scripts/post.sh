#! /usr/bin/bash

host=http://localhost
port=8080
echo "What route do you want to access (note, document, tag, link)? "
read -p ": " route

case "$route" in
note)
  read -p "Title: " TITLE
  read -p "Content: " DESCRIPTION
  data="{\"title\": \"$TITLE\", \"description\": \"$DESCRIPTION\"}"
  ;;
document)
  read -p "Title: " TITLE
  read -p "Description: " DESCRIPTION
  data="{\"title\": \"$TITLE\", \"description\": \"$DESCRIPTION\"}"
  ;;
tag)
  read -p "Title: " TITLE
  read -p "Description: " DESCRIPTION
  read -p "Color: " COLOR
  data="{\"title\": \"$TITLE\", \"description\": \"$DESCRIPTION\", \"color\": \"$COLOR\"}"
  ;;
link)
  read -p "Title: " TITLE
  read -p "Description: " DESCRIPTION
  read -p "Url: " URL
  read -p "Insert Link Type (DOCUMENT, IMAGE, PDF): " LINKTYPE
  data="{\"title\": \"$TITLE\", \"description\": \"$DESCRIPTION\", \"url\": \"$URL\", \"type\": \"$LINKTYPE\"}"
  ;;
*)
  echo "Invalid route: $route" >&2
  exit 1
  ;;
esac

echo "Data sent: $data"

curl -X POST "$host:$port/${route}s" \
  -H "Content-Type: application/json" \
  -d "${data}"
echo
