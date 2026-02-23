#!/bin/bash

echo "========================================"
echo "  滴答清单 - 启动脚本"
echo "========================================"
echo

JAVA_HOME="/www/server/jdk17/jdk-17.0.12"
JAVA_CMD="$JAVA_HOME/bin/java"
JAVA_OPTS="-Xms256m -Xmx512m"
APP_NAME="dida-web-1.0.0.jar"

if [ ! -f "$APP_NAME" ]; then
    echo "[错误] 找不到 $APP_NAME"
    echo "请确保在包含jar文件的目录下运行此脚本"
    exit 1
fi

if [ ! -d "lib" ]; then
    echo "[错误] 找不到 lib 目录"
    echo "请确保依赖jar包已复制到 lib 目录"
    exit 1
fi

if [ ! -d "config" ]; then
    echo "[警告] 找不到 config 目录，将使用内置配置"
    CONFIG_OPT=""
else
    echo "[信息] 使用 config 目录下的外部配置文件"
    CONFIG_OPT="--spring.config.location=classpath:/,file:./config/"
fi

echo "[信息] 正在启动应用..."
echo "[信息] Java路径: $JAVA_CMD"
echo "[信息] Java参数: $JAVA_OPTS"
echo

$JAVA_CMD $JAVA_OPTS -Dloader.path=lib -jar $APP_NAME $CONFIG_OPT
