@echo off
setlocal

set "MAVEN_HOME=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6"
set "MAVEN_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip"

if not exist "%MAVEN_HOME%\bin\mvn.cmd" (
    echo Downloading Maven 3.9.6...
    mkdir "%MAVEN_HOME%" 2>nul
    set "TMPFILE=%TEMP%\maven-download.zip"
    curl -fsSL "%MAVEN_URL%" -o "%TMPFILE%"
    powershell -Command "Expand-Archive -Path '%TMPFILE%' -DestinationPath '%USERPROFILE%\.m2\wrapper\dists' -Force"
    del "%TMPFILE%"
)

"%MAVEN_HOME%\bin\mvn.cmd" %*
