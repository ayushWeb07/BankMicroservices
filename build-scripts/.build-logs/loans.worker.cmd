@echo off
cd /d "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\loans"
call mvn compile jib:dockerBuild > "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\loans.log" 2>&1
if not errorlevel 1 docker push "ayushbommana07/loans:v8" >> "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\loans.log" 2>&1
echo %errorlevel% > "C:\Users\Ayush\OneDrive\Desktop\Craft\Spring Boot Projects\BankMicroservices\build-scripts\.build-logs\loans.done"
