#! /usr/bin/bash

host=http://localhost
port=8080
echo "Delete note"
echo "What route do you want to access (note, document, tag, link)? "
read -p ": " route
read -p "Insert the ${route} object id you want to delete: " id

curl -X DELETE $host:$port/${route}s/$id
