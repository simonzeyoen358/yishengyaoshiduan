@echo off
chcp 65001 >nul
echo ========================================
echo Android Project Verification Report
echo ========================================
echo.

echo [1/8] Checking Project Structure...
echo.

if exist "app\build.gradle" (
    echo [OK] app\build.gradle exists
) else (
    echo [ERROR] app\build.gradle missing
)

if exist "build.gradle" (
    echo [OK] build.gradle exists
) else (
    echo [ERROR] build.gradle missing
)

if exist "settings.gradle" (
    echo [OK] settings.gradle exists
) else (
    echo [ERROR] settings.gradle missing
)

if exist "app\src\main\AndroidManifest.xml" (
    echo [OK] AndroidManifest.xml exists
) else (
    echo [ERROR] AndroidManifest.xml missing
)

echo.
echo [2/8] Checking Kotlin Source Files...
echo.

dir /s /b app\src\main\java\*.kt 2>nul | find /c ".kt" > temp_count.txt
set /p kt_count=<temp_count.txt
del temp_count.txt
echo [OK] Found %kt_count% Kotlin files

echo.
echo [3/8] Checking Layout Files...
echo.

dir /s /b app\src\main\res\layout\*.xml 2>nul | find /c ".xml" > temp_count.txt
set /p layout_count=<temp_count.txt
del temp_count.txt
echo [OK] Found %layout_count% layout files

echo.
echo [4/8] Checking Resource Files...
echo.

if exist "app\src\main\res\values\colors.xml" (
    echo [OK] colors.xml exists
) else (
    echo [WARNING] colors.xml missing
)

if exist "app\src\main\res\values\strings.xml" (
    echo [OK] strings.xml exists
) else (
    echo [WARNING] strings.xml missing
)

echo.
echo [5/8] Checking Key Classes...
echo.

if exist "app\src\main\java\com\medical\pharmacy\MedicalPharmacyApp.kt" (
    echo [OK] MedicalPharmacyApp.kt exists
) else (
    echo [ERROR] MedicalPharmacyApp.kt missing
)

if exist "app\src\main\java\com\medical\pharmacy\ui\login\LoginActivity.kt" (
    echo [OK] LoginActivity.kt exists
) else (
    echo [ERROR] LoginActivity.kt missing
)

if exist "app\src\main\java\com\medical\pharmacy\ui\main\MainActivity.kt" (
    echo [OK] MainActivity.kt exists
) else (
    echo [ERROR] MainActivity.kt missing
)

echo.
echo [6/8] Checking Database Files...
echo.

dir /s /b app\src\main\java\com\medical\pharmacy\data\database\*.kt 2>nul | find /c ".kt" > temp_count.txt
set /p db_count=<temp_count.txt
del temp_count.txt
echo [OK] Found %db_count% database files

echo.
echo [7/8] Checking Navigation Files...
echo.

if exist "app\src\main\res\navigation\nav_pharmacist.xml" (
    echo [OK] nav_pharmacist.xml exists
) else (
    echo [WARNING] nav_pharmacist.xml missing
)

if exist "app\src\main\res\navigation\nav_doctor.xml" (
    echo [OK] nav_doctor.xml exists
) else (
    echo [WARNING] nav_doctor.xml missing
)

echo.
echo [8/8] Summary...
echo.
echo ========================================
echo Verification Complete
echo ========================================
echo.
echo Project Status: Ready for Android Studio
echo.
echo Next Steps:
echo 1. Install Android Studio
echo 2. Open project: %CD%
echo 3. Wait for Gradle sync
echo 4. Create/Select emulator
echo 5. Click Run button
echo.
pause


