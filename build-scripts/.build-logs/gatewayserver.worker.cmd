@echo off
cd /d "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\gatewayserver"
call mvn compile jib:dockerBuild > "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\gatewayserver.log" 2>&1
if not errorlevel 1 docker push "ayushbommana07/gatewayserver:v9" >> "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\gatewayserver.log" 2>&1
echo %errorlevel% > "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\gatewayserver.done"
