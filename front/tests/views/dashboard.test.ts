
import { mount } from '@vue/test-utils'
import { createPinia, setActivePinia } from 'pinia'
import ElementPlus from 'element-plus'
import Dashboard from '@/views/dashboard/index.vue'
import { jest } from '@jest/globals'

describe('控制台页面测试', () => {
  let wrapper: any

  beforeEach(() => {
    const pinia = createPinia()
    setActivePinia(pinia)
  })

  afterEach(() => {
    wrapper?.unmount()
  })

  describe('渲染测试', () => {
    it('应该正确渲染控制台页面', () => {
      wrapper = mount(Dashboard, {
        global: {
          plugins: [ElementPlus],
          stubs: {
            'el-row': true,
            'el-col': true,
            'el-card': true,
            'el-statistic': true
          }
        }
      })

      expect(wrapper.find('.dashboard-container').exists()).toBe(true)
      expect(wrapper.find('.welcome-text').exists()).toBe(true)
    })

    it('应该显示欢迎信息', () => {
      wrapper = mount(Dashboard, {
        global: {
          plugins: [ElementPlus]
        }
      })

      const welcomeText = wrapper.find('.welcome-text')
      expect(welcomeText.text()).toContain('欢迎回来')
    })
  })

  describe('统计卡片', () => {
    it('应该显示档案总数统计', async () => {
      const mockStats = {
        archiveCount: 1523,
        volumeCount: 456,
        fileCount: 1067,
        checkRate: 98.5
      }

      wrapper = mount(Dashboard, {
        global: {
          plugins: [ElementPlus]
        }
      })

      wrapper.vm.stats = mockStats
      await wrapper.vm.$nextTick()

      expect(wrapper.vm.stats.archiveCount).toBe(1523)
      expect(wrapper.vm.stats.volumeCount).toBe(456)
      expect(wrapper.vm.stats.fileCount).toBe(1067)
    })

    it('应该显示检测率', async () => {
      wrapper = mount(Dashboard, {
        global: {
          plugins: [ElementPlus]
        }
      })

      wrapper.vm.stats.checkRate = 98.5
      await wrapper.vm.$nextTick()

      const checkRateElement = wrapper.find('.check-rate')
      expect(checkRateElement.text()).toContain('98.5%')
    })
  })

  describe('数据加载', () => {
    it('应该正确加载统计数据', async () => {
      const mockStats = {
        archiveCount: 2000,
        volumeCount: 500,
        fileCount: 1500,
        checkRate: 99.0
      }

      wrapper = mount(Dashboard, {
        global: {
          plugins: [ElementPlus]
        }
      })

      // Mock API
      jest.spyOn(wrapper.vm, 'loadStats').mockResolvedValue(mockStats)

      await wrapper.vm.loadStats()

      expect(wrapper.vm.stats).toEqual(mockStats)
    })

    it('应该处理加载失败', async () => {
      wrapper = mount(Dashboard, {
        global: {
          plugins: [ElementPlus]
        }
      })

      const mockError = new Error('加载失败')
      jest.spyOn(wrapper.vm, 'loadStats').mockRejectedValue(mockError)

      await wrapper.vm.loadStats()

      expect(wrapper.vm.stats).toBeNull()
    })
  })
}
