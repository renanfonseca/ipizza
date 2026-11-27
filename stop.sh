#!/bin/bash

echo "Parando microsserviços Java e Frontend..."
pkill -f "spring-boot:run"
pkill -f "vite"

echo "Parando containers do Docker..."
docker-compose stop

echo "Tudo desligado!"
