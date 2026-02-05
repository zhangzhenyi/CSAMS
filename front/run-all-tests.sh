#!/bin/bash

# CSAMS前端完整测试脚本

echo "=================================="
echo "CSAMS前端测试套件"
echo "=================================="
echo ""

# 颜色定义
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# 1. 单元测试
echo -e "${YELLOW}步骤 1: 运行单元测试${NC}"
echo "----------------------------------"
npm run test:run
if [ $? -eq 0 ]; then
    echo -e "${GREEN}✓ 单元测试通过${NC}"
else
    echo -e "${RED}✗ 单元测试失败${NC}"
    exit 1
fi
echo ""

# 2. 生成覆盖率报告
echo -e "${YELLOW}步骤 2: 生成覆盖率报告${NC}"
echo "----------------------------------"
npm run test:coverage
if [ $? -eq 0 ]; then
    echo -e "${GREEN}✓ 覆盖率报告生成成功${NC}"
    echo "查看报告: open coverage/index.html"
else
    echo -e "${RED}✗ 覆盖率报告生成失败${NC}"
    exit 1
fi
echo ""

# 3. 检查覆盖率是否达标
echo -e "${YELLOW}步骤 3: 检查覆盖率${NC}"
echo "----------------------------------"
# 读取覆盖率（需要安装jq工具或手动检查）
echo "请检查 coverage/index.html 中的覆盖率报告"
echo "目标：95%以上"
echo ""

# 4. E2E测试
echo -e "${YELLOW}步骤 4: 运行E2E测试${NC}"
echo "----------------------------------"
npm run test:e2e
if [ $? -eq 0 ]; then
    echo -e "${GREEN}✓ E2E测试通过${NC}"
else
    echo -e "${RED}✗ E2E测试失败${NC}"
    exit 1
fi
echo ""

# 5. 总结
echo "=================================="
echo -e "${GREEN}所有测试完成！${NC}"
echo "=================================="
echo ""
echo "测试报告位置:"
echo "  - 单元测试报告: coverage/index.html"
echo "  - E2E测试报告: playwright-report/index.html"
echo ""
