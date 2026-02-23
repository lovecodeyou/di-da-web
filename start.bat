@echo off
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

if not exist "config" (
    echo [警告] 找不到 config 目录，将使用内置配置
    set CONFIG_OPT=
) else (
    echo [信息] 使用 config 目录下的外部配置文件
    set CONFIG_OPT=--spring.config.location=classpath:/,file:./config/
)

echo [信息] 正在启动应用...
echo [信息] Java参数: %JAVA_OPTS%
echo.

java %JAVA_OPTS% -Dloader.path=lib -jar %APP_NAME% %CONFIG_OPT%

pause
