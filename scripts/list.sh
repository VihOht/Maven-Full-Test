#! /usr/bin/bash

host=http://localhost
port=8080
echo "What route do you want to list (note, document, tag, link)? "
read -p ": " route

curl $host:$port/${route}s
echo
