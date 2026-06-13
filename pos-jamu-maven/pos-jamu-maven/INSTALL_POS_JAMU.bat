@echo off
title Installer POS Jamu
color 0A

echo ======================================
echo        INSTALLER POS JAMU MYSQL
echo ======================================
echo.

echo Mengecek Java...
java -version
if %errorlevel% neq 0 (
    echo Java/JDK belum terinstall. Install JDK 17 terlebih dahulu.
    pause
    exit
)

echo.
echo Mengecek Maven...
mvn -v
if %errorlevel% neq 0 (
    echo Maven belum terinstall. Install Maven terlebih dahulu.
    pause
    exit
)

echo.
echo Membuat folder C:\POS_JAMU ...
mkdir "C:\POS_JAMU"

echo Menyalin project...
xcopy /E /I /Y "%cd%" "C:\POS_JAMU"

echo.
echo Membuat file launcher...
echo @echo off > "C:\POS_JAMU\JALANKAN_POS_JAMU.bat"
echo cd /d C:\POS_JAMU >> "C:\POS_JAMU\JALANKAN_POS_JAMU.bat"
echo mvn spring-boot:run >> "C:\POS_JAMU\JALANKAN_POS_JAMU.bat"
echo pause >> "C:\POS_JAMU\JALANKAN_POS_JAMU.bat"

echo.
echo Instalasi selesai.
echo 1. Pastikan MySQL aktif.
echo 2. Buat database pos_jamu_db.
echo 3. Jalankan C:\POS_JAMU\JALANKAN_POS_JAMU.bat
echo 4. Buka http://localhost:8080
echo.
pause
