@echo off
setlocal enabledelayedexpansion

echo ==================================
echo CSAMS前端测试套件(Jest)
echo ==================================
echo.

REM 1. 单元测试
echo 步骤 1: 运行单元测试
echo ----------------------------------
call npm run test:run
if %errorlevel% neq 0 (
    echo [错误] 单元测试失败
    exit /b 1
)
echo [成功] 单元测试通过
echo.

REM 2. 总结
echo ==================================
echo 测试完成！
echo ==================================
echo.

pause
