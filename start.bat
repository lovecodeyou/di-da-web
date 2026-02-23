@echo off
setlocal enabledelayedexpansion
chcp 65001 >nul
echo ========================================
echo   滴答清单 - 启动脚本
echo ========================================
echo.

set JAVA_OPTS=-Xms256m -Xmx512m
set APP_NAME=dida-web-1.0.0.jar

if not exist "%APP_NAME%" (
    echo [错误] 找不到 %APP_NAME%
    echo 请确保在包含jar文件的目录下运行此脚本
    pause
    exit /b 1
)

if not exist "lib" (
    echo [错误] 找不到 lib 目录
    echo 请确保依赖jar包已复制到 lib 目录
    pause
    exit /b 1
)

echo [信息] 检查是否有正在运行的实例...
for /f "tokens=2" %%a in ('tasklist /fi "imagename eq java.exe" /fo list ^| findstr "%APP_NAME%"') do (
    for /f "tokens=2 delims=," %%b in ('wmic process where "commandline like '%%%APP_NAME%%%' and name='java.exe'" get processid /value 2^>nul ^| findstr "ProcessId"') do (
        set PID=%%b
    )
)

for /f "tokens=2 delims==" %%p in ('wmic process where "commandline like '%%%APP_NAME%%%' and name='java.exe'" get processid /value 2^>nul ^| findstr "ProcessId"') do (
    set PID=%%p
)

if defined PID (
    echo [警告] 检测到应用已在运行，进程PID: !PID!
    echo [信息] 正在终止旧进程...
    taskkill /F /PID !PID! >nul 2>&1
    if !errorlevel! equ 0 (
        echo [信息] 旧进程已终止
        timeout /t 2 /nobreak >nul
    ) else (
        echo [警告] 无法终止进程 !PID!，可能需要管理员权限
    )
)

if not exist "config" (
    echo [警告] 找不到 config 目录，将使用内置配置
    set CONFIG_OPT=
) else (
    echo [信息] 使用 config 目录下的外部配置文件
    set CONFIG_OPT=--spring.config.location=classpath:/,file:./config/
)

echo [信息] 正在启动应用...
echo [信息] Java参数: %JAVA_OPTS%
set "START_CMD=java %JAVA_OPTS% -Dloader.path=lib -jar %APP_NAME% %CONFIG_OPT%"
echo [信息] 启动命令: !START_CMD!
echo.

!START_CMD!

endlocal
pause
