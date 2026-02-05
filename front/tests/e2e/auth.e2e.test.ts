import { describe, it, expect, beforeAll, afterAll } from 'vitest'
import { page } from '@playwright/test'

describe('认证E2E测试', () => {
  beforeAll(async () => {
    await page.goto('http://localhost:5173')
  })

  afterAll(async () => {
    await page.close()
  })

  describe('登录流程', () => {
    it('应该成功登录系统', async () => {
      // 等待页面加载
      await page.waitForSelector('.login-container')

      // 输入用户名
      await page.fill('input[placeholder="请输入用户名"]', 'admin')

      // 输入密码
      await page.fill('input[type="password"]', 'Csams@2024')

      // 点击登录按钮
      await page.click('.login-button')

      // 等待跳转到控制台
      await page.waitForURL('**/dashboard')

      // 验证页面标题
      const title = await page.textContent('.welcome-text')
      expect(title).toContain('欢迎回来')
    })

    it('登录失败应该显示错误提示', async () => {
      await page.goto('http://localhost:5173')
      await page.waitForSelector('.login-container')

      // 输入错误的用户名和密码
      await page.fill('input[placeholder="请输入用户名"]', 'invalid')
      await page.fill('input[type="password"]', 'wrong')

      // 点击登录按钮
      await page.click('.login-button')

      // 等待错误提示
      await page.waitForSelector('.el-message--error')

      // 验证错误消息
      const errorMessage = await page.textContent('.el-message--error')
      expect(errorMessage).toBeTruthy()
    })

    it('应该支持记住密码', async () => {
      await page.goto('http://localhost:5173')
      await page.waitForSelector('.login-container')

      // 勾选记住密码
      await page.check('.remember-password')

      // 输入用户名和密码
      await page.fill('input[placeholder="请输入用户名"]', 'admin')
      await page.fill('input[type="password"]', 'Csams@2024')

      // 点击登录
      await page.click('.login-button')

      // 刷新页面
      await page.reload()

      // 验证用户名是否记住
      const rememberedUsername = await page.inputValue('input[placeholder="请输入用户名"]')
      expect(rememberedUsername).toBe('admin')
    })
  })

  describe('登出流程', () => {
    beforeEach(async () => {
      // 先登录
      await page.goto('http://localhost:5173')
      await page.waitForSelector('.login-container')
      await page.fill('input[placeholder="请输入用户名"]', 'admin')
      await page.fill('input[type="password"]', 'Csams@2024')
      await page.click('.login-button')
      await page.waitForURL('**/dashboard')
    })

    it('应该成功登出', async () => {
      // 点击登出按钮
      await page.click('.logout-button')

      // 等待跳转到登录页
      await page.waitForURL('**/login')

      // 验证URL
      const url = page.url()
      expect(url).toContain('/login')
    })
  })

  describe('权限控制', () => {
    it('未登录应该跳转到登录页', async () => {
      await page.goto('http://localhost:5173/dashboard')

      // 等待跳转到登录页
      await page.waitForURL('**/login')

      expect(page.url()).toContain('/login')
    })

    it('已登录应该可以访问受保护页面', async () => {
      // 先登录
      await page.goto('http://localhost:5173')
      await page.fill('input[placeholder="请输入用户名"]', 'admin')
      await page.fill('input[type="password"]', 'Csams@2024')
      await page.click('.login-button')
      await page.waitForURL('**/dashboard')

      // 访问受保护页面
      await page.goto('http://localhost:5173/archive/collection')

      // 验证页面可以访问
      const title = await page.textContent('.page-title')
      expect(title).toContain('档案收集')
    })
  })
})
