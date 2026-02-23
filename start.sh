#!/bin/bash

echo "========================================"
echo "  滴答清单 - 启动脚本"
echo "========================================"
echo

JAVA_HOME="/www/server/jdk17/jdk-17.0.12"
JAVA_CMD="$JAVA_HOME/bin/java"
JAVA_OPTS="-Xms256m -Xmx512m"
APP_NAME="dida-web-1.0.0.jar"
LOG_FILE="nohup.out"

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

echo "[信息] 检查是否有正在运行的实例..."
PID=$(ps -ef | grep "$APP_NAME" | grep -v grep | awk '{print $2}')

if [ -n "$PID" ]; then
    echo "[警告] 检测到应用已在运行，进程PID: $PID"
    echo "[信息] 正在终止旧进程..."
    kill -9 $PID 2>/dev/null
    if [ $? -eq 0 ]; then
        echo "[信息] 旧进程已终止"
        sleep 2
    else
        echo "[警告] 无法终止进程 $PID，可能需要root权限"
    fi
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
echo "[信息] 日志文件: $LOG_FILE"
START_CMD="nohup $JAVA_CMD $JAVA_OPTS -Dloader.path=lib -jar $APP_NAME $CONFIG_OPT > $LOG_FILE 2>&1 &"
echo "[信息] 启动命令: $START_CMD"
echo

nohup $JAVA_CMD $JAVA_OPTS -Dloader.path=lib -jar $APP_NAME $CONFIG_OPT > $LOG_FILE 2>&1 &

sleep 1
NEW_PID=$(ps -ef | grep "$APP_NAME" | grep -v grep | awk '{print $2}')
if [ -n "$NEW_PID" ]; then
    echo "[成功] 应用已启动，进程PID: $NEW_PID"
    echo "[提示] 查看日志: tail -f $LOG_FILE"
else
    echo "[错误] 应用启动失败，请检查日志: $LOG_FILE"
fi
