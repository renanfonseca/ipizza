#!/bin/bash

echo "1. Subindo bancos PostgreSQL no Docker..."
docker-compose up -d

mkdir -p .logs

echo "2. Iniciando Eureka Discovery Server (8761)..."
(cd services/eureka-discovery-server-service && mvn spring-boot:run > ../../.logs/eureka.log 2>&1) &
sleep 8

echo "3. Iniciando Auth, Menu, Gateway e BFF..."
(cd services/auth-service && mvn spring-boot:run > ../../.logs/auth.log 2>&1) &
(cd services/menu-service && mvn spring-boot:run > ../../.logs/menu.log 2>&1) &
(cd services/api-gateway && mvn spring-boot:run > ../../.logs/gateway.log 2>&1) &
(cd services/web-bff && mvn spring-boot:run > ../../.logs/bff.log 2>&1) &
(cd services/order-service && mvn spring-boot:run > ../../.logs/order.log 2>&1) &


echo "4. Iniciando Frontend React (5173)..."
(cd frontend && npm run dev > ../.logs/frontend.log 2>&1) &

echo "Tudo iniciado! Os logs estão na pasta .logs/"
echo "Acesse: http://localhost:5173"
