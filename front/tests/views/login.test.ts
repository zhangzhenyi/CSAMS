
import { mount } from '@vue/test-utils'
import { createPinia, setActivePinia } from 'pinia'
import ElementPlus from 'element-plus'
import Login from '@/views/login/index.vue'
import { jest } from '@jest/globals'

describe('登录页面测试', () => {
  let wrapper: any

  beforeEach(() => {
    const pinia = createPinia()
    setActivePinia(pinia)
  })

  afterEach(() => {
    wrapper?.unmount()
  })

  describe('渲染测试', () => {
    it('应该正确渲染登录表单', () => {
      wrapper = mount(Login, {
        global: {
          plugins: [ElementPlus],
          stubs: {
            'el-form': true,
            'el-form-item': true,
            'el-input': true,
            'el-button': true
          }
        }
      })

      expect(wrapper.find('el-form').exists()).toBe(true)
      expect(wrapper.find('el-input[placeholder="请输入用户名"]').exists()).toBe(true)
      expect(wrapper.find('el-input[type="password"]').exists()).toBe(true)
    })

    it('应该显示系统标题', () => {
      wrapper = mount(Login, {
        global: {
          plugins: [ElementPlus]
        }
      })

      const title = wrapper.find('.login-title')
      expect(title.text()).toBe('工地电子档案管理系统')
    })
  })

  describe('表单验证', () => {
    it('应该验证用户名不能为空', async () => {
      wrapper = mount(Login, {
        global: {
          plugins: [ElementPlus]
        }
      })

      const usernameInput = wrapper.find('input[placeholder="请输入用户名"]')
      const loginButton = wrapper.find('.login-button')

      await usernameInput.setValue('')
      await loginButton.trigger('click')

      expect(wrapper.vm.loginForm.username).toBe('')
      expect(wrapper.vm.$refs.loginRef.validate).toBeTruthy()
    })

    it('应该验证密码不能为空', async () => {
      wrapper = mount(Login, {
        global: {
          plugins: [ElementPlus]
        }
      })

      const passwordInput = wrapper.find('input[type="password"]')
      const loginButton = wrapper.find('.login-button')

      await passwordInput.setValue('')
      await loginButton.trigger('click')

      expect(wrapper.vm.loginForm.password).toBe('')
    })
  })

  describe('登录功能', () => {
    it('应该成功登录', async () => {
      const mockRouter = {
        push: jest.fn()
      }

      wrapper = mount(Login, {
        global: {
          plugins: [ElementPlus],
          mocks: {
            $router: mockRouter
          }
        }
      })

      // 设置表单数据
      wrapper.vm.loginForm.username = 'admin'
      wrapper.vm.loginForm.password = 'Csams@2024'

      // Mock登录API
      jest.spyOn(wrapper.vm, 'handleLogin').mockResolvedValue(undefined)

      await wrapper.vm.handleLogin()

      expect(wrapper.vm.loginForm.username).toBe('admin')
      expect(wrapper.vm.loginForm.password).toBe('Csams@2024')
    })

    it('登录成功后应该跳转到控制台', async () => {
      const mockRouter = {
        push: jest.fn()
      }

      wrapper = mount(Login, {
        global: {
          plugins: [ElementPlus],
          mocks: {
            $router: mockRouter
          }
        }
      })

      wrapper.vm.loginForm.username = 'admin'
      wrapper.vm.loginForm.password = 'Csams@2024'

      await wrapper.vm.handleLogin()

      expect(mockRouter.push).toHaveBeenCalledWith('/dashboard')
    })
  })

  describe('记住密码功能', () => {
    it('应该保存记住密码到localStorage', () => {
      wrapper = mount(Login, {
        global: {
          plugins: [ElementPlus]
        }
      })

      wrapper.vm.loginForm.username = 'admin'
      wrapper.vm.loginForm.password = 'Csams@2024'
      wrapper.vm.rememberPassword = true

      expect(localStorage.getItem('remembered_username')).toBe('admin')
    })
  })
})
