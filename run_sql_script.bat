@echo off

REM 下载MySQL驱动（如果不存在）
if not exist mysql-connector-j-8.0.33.jar (
    echo 下载MySQL驱动...
    powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.0.33/mysql-connector-j-8.0.33.jar' -OutFile 'mysql-connector-j-8.0.33.jar'"
)

REM 编译Java程序
echo 编译Java程序...
javac -cp mysql-connector-j-8.0.33.jar RunSqlScript.java

REM 运行Java程序
echo 执行SQL脚本...
java -cp .;mysql-connector-j-8.0.33.jar RunSqlScript

REM 清理编译文件
REM del RunSqlScript.class

echo 执行完成，请按任意键退出...
pause