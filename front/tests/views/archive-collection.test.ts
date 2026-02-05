
import { mount } from '@vue/test-utils'
import { createPinia, setActivePinia } from 'pinia'
import ElementPlus from 'element-plus'
import ArchiveCollection from '@/views/archive/collection.vue'
import { jest } from '@jest/globals'

describe('档案收集页面测试', () => {
  let wrapper: any

  beforeEach(() => {
    const pinia = createPinia()
    setActivePinia(pinia)
  })

  afterEach(() => {
    wrapper?.unmount()
  })

  describe('渲染测试', () => {
    it('应该正确渲染档案收集页面', () => {
      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus],
          stubs: {
            'el-table': true,
            'el-button': true,
            'el-dialog': true,
            'el-form': true
          }
        }
      })

      expect(wrapper.find('.archive-collection-container').exists()).toBe(true)
      expect(wrapper.find('el-table').exists()).toBe(true)
    })

    it('应该显示搜索栏', () => {
      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      expect(wrapper.find('.search-bar').exists()).toBe(true)
    })

    it('应该显示操作按钮', () => {
      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      expect(wrapper.find('.btn-add').exists()).toBe(true)
      expect(wrapper.find('.btn-import').exists()).toBe(true)
    })
  })

  describe('搜索功能', () => {
    it('应该根据档案类型搜索', async () => {
      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      wrapper.vm.searchForm.archiveType = 'QUALITY'
      await wrapper.vm.handleSearch()

      expect(wrapper.vm.searchForm.archiveType).toBe('QUALITY')
      expect(wrapper.vm.currentPage).toBe(1)
    })

    it('应该根据项目年度搜索', async () => {
      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      wrapper.vm.searchForm.projectYear = '2024'
      await wrapper.vm.handleSearch()

      expect(wrapper.vm.searchForm.projectYear).toBe('2024')
    })

    it('应该重置搜索条件', async () => {
      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      wrapper.vm.searchForm.archiveType = 'QUALITY'
      wrapper.vm.searchForm.projectYear = '2024'
      await wrapper.vm.handleReset()

      expect(wrapper.vm.searchForm.archiveType).toBe('')
      expect(wrapper.vm.searchForm.projectYear).toBe('')
    })
  })

  describe('档案管理', () => {
    it('应该打开新增对话框', async () => {
      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      await wrapper.vm.handleAdd()

      expect(wrapper.vm.dialogVisible).toBe(true)
      expect(wrapper.vm.dialogTitle).toBe('新增档案')
    })

    it('应该打开编辑对话框', async () => {
      const mockArchive = {
        id: 1,
        archiveCode: 'A001',
        archiveTitle: '测试档案',
        archiveType: 'QUALITY'
      }

      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      await wrapper.vm.handleEdit(mockArchive)

      expect(wrapper.vm.dialogVisible).toBe(true)
      expect(wrapper.vm.dialogTitle).toBe('编辑档案')
      expect(wrapper.vm.formData.archiveCode).toBe('A001')
    })

    it('应该删除档案', async () => {
      const mockArchive = {
        id: 1,
        archiveCode: 'A001'
      }

      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      // Mock删除API
      jest.spyOn(wrapper.vm, 'deleteArchive').mockResolvedValue(undefined)

      await wrapper.vm.handleDelete(mockArchive)

      expect(wrapper.vm.deleteArchive).toHaveBeenCalledWith(mockArchive.id)
    })
  })

  describe('分页功能', () => {
    it('应该正确处理分页', async () => {
      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      wrapper.vm.pageSize = 20
      wrapper.vm.total = 100

      expect(wrapper.vm.totalPages).toBe(5)

      await wrapper.vm.handlePageChange(2)

      expect(wrapper.vm.currentPage).toBe(2)
    })

    it('应该改变每页显示数量', async () => {
      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      await wrapper.vm.handleSizeChange(50)

      expect(wrapper.vm.pageSize).toBe(50)
      expect(wrapper.vm.currentPage).toBe(1)
    })
  })

  describe('数据加载', () => {
    it('应该加载档案列表', async () => {
      const mockArchives = [
        { id: 1, archiveCode: 'A001', archiveTitle: '测试档案1' },
        { id: 2, archiveCode: 'A002', archiveTitle: '测试档案2' }
      ]

      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      jest.spyOn(wrapper.vm, 'loadArchives').mockResolvedValue({
        records: mockArchives,
        total: 2
      })

      await wrapper.vm.loadArchives()

      expect(wrapper.vm.archiveList).toEqual(mockArchives)
      expect(wrapper.vm.total).toBe(2)
    })

    it('应该处理加载失败', async () => {
      wrapper = mount(ArchiveCollection, {
        global: {
          plugins: [ElementPlus]
        }
      })

      const mockError = new Error('加载失败')
      jest.spyOn(wrapper.vm, 'loadArchives').mockRejectedValue(mockError)

      await wrapper.vm.loadArchives()

      expect(wrapper.vm.archiveList).toEqual([])
    })
  })
})
