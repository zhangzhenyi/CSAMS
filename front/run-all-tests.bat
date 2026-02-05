@echo off
setlocal enabledelayedexpansion

echo ==================================
echo CSAMS前端测试套件
echo ==================================
echo.

REM 颜色定义(Windows 10+)
for /F %%a in ('echo prompt $E^|cmd') do set "ESC=%%a"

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

REM 2. 生成覆盖率报告
echo 步骤 2: 生成覆盖率报告
echo ----------------------------------
call npm run test:coverage
if %errorlevel% neq 0 (
    echo [错误] 覆盖率报告生成失败
    exit /b 1
)
echo [成功] 覆盖率报告生成成功
echo 请查看报告: coverage\index.html
echo.

REM 3. 检查覆盖率目标
echo 步骤 3: 检查覆盖率
echo ----------------------------------
echo 目标覆盖率: 95%%以上
echo 请打开 coverage\index.html 查看详细报告
echo.

REM 4. E2E测试
echo 步骤 4: 运行E2E测试
echo ----------------------------------
call npm run test:e2e
if %errorlevel% neq 0 (
    echo [错误] E2E测试失败
    exit /b 1
)
echo [成功] E2E测试通过
echo.

REM 5. 总结
echo ==================================
echo 所有测试完成！
echo ==================================
echo.
echo 测试报告位置:
echo   - 单元测试报告: coverage\index.html
echo   - E2E测试报告: playwright-report\index.html
echo.

pause
