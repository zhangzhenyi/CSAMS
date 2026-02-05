/**
 * 工具函数单元测试
 */
import { describe, it, expect } from '@jest/globals'
import {
  validateUsername,
  validatePassword,
  validatePhone,
  validateEmail
} from '@/utils/validate'

describe('验证工具函数', () => {
  describe('validateUsername - 用户名验证', () => {
    it('应该验证有效的用户名', () => {
      expect(validateUsername('admin')).toBe(true)
      expect(validateUsername('user123')).toBe(true)
      expect(validateUsername('test_user')).toBe(true)
      expect(validateUsername('Test1234')).toBe(true)
    })

    it('应该拒绝无效的用户名', () => {
      expect(validateUsername('')).toBe(false)
      expect(validateUsername('abc')).toBe(false) // 太短
      expect(validateUsername('a'.repeat(21))).toBe(false) // 太长
      expect(validateUsername('user@name')).toBe(false) // 包含特殊字符
      expect(validateUsername('用户名')).toBe(false) // 包含中文
      expect(validateUsername('user name')).toBe(false) // 包含空格
    })

    it('应该验证边界值', () => {
      expect(validateUsername('abcd')).toBe(true) // 最小长度
      expect(validateUsername('a'.repeat(20))).toBe(true) // 最大长度
      expect(validateUsername('abc')).toBe(false) // 少1个字符
      expect(validateUsername('a'.repeat(21))).toBe(false) // 多1个字符
    })
  })

  describe('validatePassword - 密码验证', () => {
    it('应该验证有效的密码', () => {
      expect(validatePassword('Abc12345')).toBe(true)
      expect(validatePassword('Password1')).toBe(true)
      expect(validatePassword('Test@123')).toBe(true)
      expect(validatePassword('Admin2024')).toBe(true)
    })

    it('应该拒绝无效的密码', () => {
      expect(validatePassword('')).toBe(false)
      expect(validatePassword('password')).toBe(false) // 没有数字和大写字母
      expect(validatePassword('PASSWORD')).toBe(false) // 没有数字和小写字母
      expect(validatePassword('12345678')).toBe(false) // 没有字母
      expect(validatePassword('Abcdefgh')).toBe(false) // 没有数字
      expect(validatePassword('ABC12345')).toBe(false) // 没有小写字母
      expect(validatePassword('Abc123')).toBe(false) // 太短
      expect(validatePassword('A'.repeat(21))).toBe(false) // 太长
    })

    it('应该验证边界值', () => {
      expect(validatePassword('Abc12345')).toBe(true) // 最小长度 8
      expect(validatePassword('Abcdefgh1')).toBe(true) // 9 字符
      expect(validatePassword('Abc1234')).toBe(false) // 少1个字符
      expect(validatePassword('Abcdefgh12345678901')).toBe(true) // 最大长度 19
      expect(validatePassword('Abcdefgh123456789012')).toBe(true) // 最大长度 20
      expect(validatePassword('Abcdefgh1234567890123')).toBe(false) // 超过最大长度 21
    })

    it('应该允许特殊字符', () => {
      expect(validatePassword('Abc@12345')).toBe(true)
      expect(validatePassword('Abc!12345')).toBe(true)
      expect(validatePassword('Abc%12345')).toBe(true)
      expect(validatePassword('Abc*12345')).toBe(true)
      expect(validatePassword('Abc?12345')).toBe(true)
      expect(validatePassword('Abc&12345')).toBe(true)
    })
  })

  describe('validatePhone - 手机号验证', () => {
    it('应该验证有效的手机号', () => {
      expect(validatePhone('13800138000')).toBe(true)
      expect(validatePhone('13912345678')).toBe(true)
      expect(validatePhone('18600001111')).toBe(true)
      expect(validatePhone('15899998888')).toBe(true)
      expect(validatePhone('15012345678')).toBe(true)
    })

    it('应该拒绝无效的手机号', () => {
      expect(validatePhone('')).toBe(false)
      expect(validatePhone('12345678901')).toBe(false) // 以1开头但第二位不对
      expect(validatePhone('1380013800')).toBe(false) // 少一位
      expect(validatePhone('138001380000')).toBe(false) // 多一位
      expect(validatePhone('10800138000')).toBe(false) // 第二位为0
      expect(validatePhone('12800138000')).toBe(false) // 第二位为2
      expect(validatePhone('abc12345678')).toBe(false) // 包含字母
      expect(validatePhone('138 0013 8000')).toBe(false) // 包含空格
      expect(validatePhone('+8613800138000')).toBe(false) // 包含国际区号
    })

    it('应该验证所有有效的运营商号段', () => {
      // 中国移动
      expect(validatePhone('13900000000')).toBe(true)
      expect(validatePhone('13800000000')).toBe(true)
      expect(validatePhone('13700000000')).toBe(true)
      expect(validatePhone('13600000000')).toBe(true)
      expect(validatePhone('13500000000')).toBe(true)
      expect(validatePhone('13400000000')).toBe(true)
      expect(validatePhone('15900000000')).toBe(true)
      expect(validatePhone('15800000000')).toBe(true)
      expect(validatePhone('15700000000')).toBe(true)
      expect(validatePhone('15000000000')).toBe(true)

      // 中国联通
      expect(validatePhone('13000000000')).toBe(true)
      expect(validatePhone('13100000000')).toBe(true)
      expect(validatePhone('13200000000')).toBe(true)
      expect(validatePhone('15500000000')).toBe(true)
      expect(validatePhone('15600000000')).toBe(true)
      expect(validatePhone('18500000000')).toBe(true)
      expect(validatePhone('18600000000')).toBe(true)

      // 中国电信
      expect(validatePhone('13300000000')).toBe(true)
      expect(validatePhone('15300000000')).toBe(true)
      expect(validatePhone('18000000000')).toBe(true)
      expect(validatePhone('18100000000')).toBe(true)
      expect(validatePhone('18900000000')).toBe(true)
    })
  })

  describe('validateEmail - 邮箱验证', () => {
    it('应该验证有效的邮箱地址', () => {
      expect(validateEmail('user@example.com')).toBe(true)
      expect(validateEmail('test.user@example.com')).toBe(true)
      expect(validateEmail('user_name@example.com')).toBe(true)
      expect(validateEmail('user123@example.com')).toBe(true)
      expect(validateEmail('user@domain.co.uk')).toBe(true)
      expect(validateEmail('user@sub.domain.com')).toBe(true)
    })

    it('应该拒绝无效的邮箱地址', () => {
      expect(validateEmail('')).toBe(false)
      expect(validateEmail('user')).toBe(false) // 没有@和域名
      expect(validateEmail('@example.com')).toBe(false) // 没有用户名
      expect(validateEmail('user@')).toBe(false) // 没有域名
      expect(validateEmail('user@example')).toBe(false) // 没有顶级域名
      expect(validateEmail('user@@example.com')).toBe(false) // 多个@
      expect(validateEmail('user@example.')).toBe(false) // 顶级域名为空
    })

    it('应该允许特殊字符', () => {
      expect(validateEmail('user.name@example.com')).toBe(true)
      expect(validateEmail('user+tag@example.com')).toBe(true)
      expect(validateEmail('user_name@example.com')).toBe(true)
      expect(validateEmail('user-name@example.com')).toBe(true)
      expect(validateEmail('user%name@example.com')).toBe(true)
    })

    it('应该验证不同顶级域名', () => {
      expect(validateEmail('user@example.com')).toBe(true)
      expect(validateEmail('user@example.net')).toBe(true)
      expect(validateEmail('user@example.org')).toBe(true)
      expect(validateEmail('user@example.edu')).toBe(true)
      expect(validateEmail('user@example.io')).toBe(true)
      expect(validateEmail('user@example.co')).toBe(true)
      expect(validateEmail('user@example.cn')).toBe(true)
    })
  })
})
