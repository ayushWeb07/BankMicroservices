@echo off
cd /d "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\eurekaserver"
call mvn compile jib:dockerBuild > "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\eurekaserver.log" 2>&1
if not errorlevel 1 docker push "ayushbommana07/eurekaserver:v8" >> "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\eurekaserver.log" 2>&1
echo %errorlevel% > "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\eurekaserver.done"
