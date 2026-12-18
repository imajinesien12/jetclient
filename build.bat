@echo off
chcp 65001 >nul
where java >nul 2>nul || (echo Java belum terpasang. Pasang JDK 21 dari https://adoptium.net lalu jalankan file ini lagi. & pause & exit /b 1)
if not exist gradle-8.12 (
  echo Mengunduh Gradle, tunggu sebentar...
  powershell -Command "Invoke-WebRequest https://services.gradle.org/distributions/gradle-8.12-bin.zip -OutFile g.zip; Expand-Archive g.zip -DestinationPath . -Force; Remove-Item g.zip"
)
call gradle-8.12\bin\gradle.bat build --no-daemon
if errorlevel 1 (echo. & echo BUILD GAGAL. Salin pesan error di atas dan kirim ke Claude. & pause & exit /b 1)
if not exist HASIL mkdir HASIL
copy /Y build\libs\jetclient-0.1.0.jar HASIL >nul
echo.
echo SELESAI. Ambil file jetclient-0.1.0.jar di folder HASIL.
pause
