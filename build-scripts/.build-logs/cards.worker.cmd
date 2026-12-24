@echo off
cd /d "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\cards"
call mvn compile jib:dockerBuild > "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\cards.log" 2>&1
if not errorlevel 1 docker push "ayushbommana07/cards:v5" >> "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\cards.log" 2>&1
echo %errorlevel% > "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\cards.done"
