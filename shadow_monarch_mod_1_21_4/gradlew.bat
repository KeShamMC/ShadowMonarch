@rem Gradle startup script for Windows
@echo off
setlocal
set DIRNAME=%~dp0
set APP_BASE_NAME=%~n0
set DEFAULT_JVM_OPTS=

set JAVA_EXE=java.exe
%JAVA_EXE% -version >NUL 2>&1
if %ERRORLEVEL% neq 0 (
  echo ERROR: Java is not installed or not on PATH.
  echo Install JDK 21 and try again.
  exit /b 1
)

if exist "%DIRNAME%gradle\wrapper\gradle-wrapper.jar" (
  "%JAVA_EXE%" %DEFAULT_JVM_OPTS% -classpath "%DIRNAME%gradle\wrapper\gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain %*
) else (
  echo ERROR: gradle-wrapper.jar is missing.
  echo Quick fix: install Gradle, then run: gradle %*
  echo Or open this folder in IntelliJ and use the Gradle panel/runClient.
  exit /b 1
)
