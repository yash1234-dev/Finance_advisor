@REM Maven Wrapper startup batch script
@REM
@REM Required ENV vars:
@REM JAVA_HOME - location of a JDK home dir
@REM

@echo off
setlocal

set WRAPPER_JAR="%~dp0\.mvn\wrapper\maven-wrapper.jar"
set WRAPPER_PROPERTIES="%~dp0\.mvn\wrapper\maven-wrapper.properties"
set MAVEN_PROJECTBASEDIR=%~dp0

@REM Find java.exe
if defined JAVA_HOME goto findJavaFromJavaHome

set JAVA_EXE=java.exe
%JAVA_EXE% -version >NUL 2>&1
if %ERRORLEVEL% equ 0 goto checkMavenWrapper
echo ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH.
goto error

:findJavaFromJavaHome
set JAVA_HOME=%JAVA_HOME:"=%
set JAVA_EXE=%JAVA_HOME%\bin\java.exe
if exist "%JAVA_EXE%" goto checkMavenWrapper
echo ERROR: JAVA_HOME is set to an invalid directory: %JAVA_HOME%
goto error

:checkMavenWrapper
@REM Use Maven Wrapper if maven-wrapper.jar exists, otherwise download it
if exist %WRAPPER_JAR% goto runWrapper

@REM Download maven-wrapper.jar
echo Downloading Maven Wrapper...
for /f "tokens=2 delims==" %%a in ('findstr /i "wrapperUrl" %WRAPPER_PROPERTIES%') do set WRAPPER_URL=%%a
if "%WRAPPER_URL%"=="" set WRAPPER_URL=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar
powershell -Command "(New-Object Net.WebClient).DownloadFile('%WRAPPER_URL%', '%~dp0\.mvn\wrapper\maven-wrapper.jar')"

:runWrapper
@REM Extract distributionUrl from maven-wrapper.properties
for /f "tokens=2 delims==" %%a in ('findstr /i "distributionUrl" %WRAPPER_PROPERTIES%') do set DIST_URL=%%a

@REM Set up Maven location
set MAVEN_USER_HOME=%USERPROFILE%\.m2\wrapper
set DIST_NAME=apache-maven-3.9.6
set MAVEN_HOME=%MAVEN_USER_HOME%\dists\%DIST_NAME%

if exist "%MAVEN_HOME%\bin\mvn.cmd" goto runMaven

@REM Download and extract Maven
echo Downloading Maven distribution...
set DIST_ZIP=%MAVEN_USER_HOME%\dists\%DIST_NAME%.zip
if not exist "%MAVEN_USER_HOME%\dists" mkdir "%MAVEN_USER_HOME%\dists"
powershell -Command "(New-Object Net.WebClient).DownloadFile('%DIST_URL%', '%DIST_ZIP%')"
echo Extracting Maven...
powershell -Command "Expand-Archive -Path '%DIST_ZIP%' -DestinationPath '%MAVEN_USER_HOME%\dists' -Force"

:runMaven
"%MAVEN_HOME%\bin\mvn.cmd" %*
goto end

:error
exit /b 1

:end
endlocal
