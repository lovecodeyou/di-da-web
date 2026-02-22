#!/bin/bash

echo "========================================"
echo "  滴答清单 - 启动脚本"
echo "========================================"
echo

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

echo "[信息] 正在启动应用..."
echo "[信息] Java参数: $JAVA_OPTS"
echo

java $JAVA_OPTS -Dloader.path=lib -jar $APP_NAME
