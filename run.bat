@echo off
setlocal
set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.11.10-hotspot"
set "PATH=%JAVA_HOME%\bin;C:\Program Files\NetBeans-21\netbeans\java\maven\bin;%PATH%"
cd /d "%~dp0"

if exist "target\AplikasiMahasigma_50423376-1.0-SNAPSHOT-jar-with-dependencies.jar" (
    start "" "%JAVA_HOME%\bin\javaw.exe" -jar "target\AplikasiMahasigma_50423376-1.0-SNAPSHOT-jar-with-dependencies.jar"
) else (
    call .\mvnw.cmd compile exec:java
)
