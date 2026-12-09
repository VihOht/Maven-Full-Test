#! /usr/bin/bash

host=http://localhost
port=8080
echo "What is the route you want to acess (note; document; tag; link)"
read -p ": " route
read -p "Insert the $route id: " noteId

curl $host:$port/${route}s/$noteId
echo
