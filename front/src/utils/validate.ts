/**
 * 验证工具函数
 */

// 验证用户名
export const validateUsername = (username: string): boolean => {
  const reg = /^[a-zA-Z0-9_]{4,20}$/
  return reg.test(username)
}

// 验证密码
export const validatePassword = (password: string): boolean => {
  const reg = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)[a-zA-Z\d@$!%*?&]{8,20}$/
  return reg.test(password)
}

// 验证手机号
export const validatePhone = (phone: string): boolean => {
  const reg = /^1[3-9]\d{9}$/
  return reg.test(phone)
}

// 验证邮箱
export const validateEmail = (email: string): boolean => {
  const reg = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/
  return reg.test(email)
}
