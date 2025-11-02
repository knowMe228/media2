@if rem == rem && (%_X%) == (%)  setlocal enableextensions disabledelayedexpansion
@rem ##########################################################################
@rem
@rem Copyright © 2015-2021 the original author or authors.
@rem
@rem Licensed under the Apache License, Version 2.0 (the "License");
@rem you may not use this file except in compliance with the License.
@rem You may obtain a copy of the License at
@rem
@rem      https://www.apache.org/licenses/LICENSE-2.0
@rem
@rem Unless required by applicable law or agreed to in writing, software
@rem distributed under the License is distributed on an "AS IS" BASIS,
@rem WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
@rem See the License for the specific language governing permissions and
@rem limitations under the License.
@rem

@rem Add default JVM options here. You can also use JAVA_OPTS and GRADLE_OPTS to pass JVM options to this script.
set DEFAULT_JVM_OPTS="-Xmx64m" "-Xms64m"

@rem Use the maximum available, or set MAX_JOBS explicitly
if not defined MAX_JOBS set MAX_JOBS=1

@rem Set the name of the Gradle wrapper JAR file
if not defined GRADLE_WRAPPER_JAR_FILE set GRADLE_WRAPPER_JAR_FILE=gradle-wrapper.jar

@rem Find the project root directory
set "WRAPPER_ROOT_DIR=%~dp0"
:findProjectRoot
if exist "%WRAPPER_ROOT_DIR%gradle\wrapper\%GRADLE_WRAPPER_JAR_FILE%" goto foundProjectRoot
for /f "delims=." %%i in ("%WRAPPER_ROOT_DIR%.") do set "WRAPPER_ROOT_DIR=%%~dpi"
if not "%WRAPPER_ROOT_DIR%" == "" goto findProjectRoot
echo Couldn't find the project root directory. Are you sure this is a Gradle project? >&2
exit /b 1
:foundProjectRoot

set "GRADLE_OPTS=%GRADLE_OPTS% -Dorg.gradle.appname=%~n0"

@rem Find the Java command
call :findJavaFromJavaHome
if defined JAVA_HOME goto foundJavaFromJavaHome
set JAVA_EXE=java.exe
"%JAVA_EXE%" -version >NUL 2>&1
if %ERRORLEVEL% equ 0 goto execute
echo. >&2
echo ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH. >&2
echo. >&2
echo Please set the JAVA_HOME variable in your environment to match the >&2
echo location of your Java installation. >&2
exit /b 1
:foundJavaFromJavaHome
set JAVA_EXE="%JAVA_HOME%\bin\java.exe"
if exist %JAVA_EXE% goto execute
echo. >&2
echo ERROR: JAVA_HOME is set to an invalid directory: %JAVA_HOME% >&2
echo. >&2
echo Please set the JAVA_HOME variable in your environment to match the >&2
echo location of your Java installation. >&2
exit /b 1
:execute
@rem Setup the command line
set CLASSPATH=%WRAPPER_ROOT_DIR%gradle\wrapper\%GRADLE_WRAPPER_JAR_FILE%

@rem Execute Gradle
"%JAVA_EXE%" %DEFAULT_JVM_OPTS% %JAVA_OPTS% %GRADLE_OPTS% "-Dorg.gradle.appname=%~n0" -classpath "%CLASSPATH%" org.gradle.wrapper.GradleWrapperMain %*
exit /b %ERRORLEVEL%

:findJavaFromJavaHome
set "JAVA_HOME=%~f0"
:findJavaHome
if not exist "%JAVA_HOME%\bin\java.exe" goto findJavaHomeUp
goto :EOF
:findJavaHomeUp
if not "%JAVA_HOME:~-12%" == "\bin\java.exe" goto done
set "JAVA_HOME=%JAVA_HOME:~0,-12%"
goto findJavaHome
:done
exit /b 0