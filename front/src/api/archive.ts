/**
 * 档案相关API
 */
import { http } from '@/utils/request'
import type { PageRequest, PageResponse, ApiResponse } from '@/types'

export interface ArchiveType {
  id: number
  typeName: string
  typeCode: string
  description?: string
  icon?: string
  sortOrder: number
  status: number
}

export interface ArchiveCategory {
  id: number
  typeId: number
  categoryName: string
  categoryCode: string
  parentId?: number
  retentionCode?: string
  securityCode?: string
  sortOrder: number
}

export interface ArchiveVolume {
  id: number
  volumeNo: string
  volumeTitle: string
  year: string
  retentionCode: string
  securityCode: string
  typeId: number
  catalogId?: number
  projectId?: number
  section: string
  unitProject: string
  divisionProject: string
  itemProject: string
  fileCount: number
  pageCount: number
  archiveDate?: string
  status: number
  remark?: string
  createTime?: string
  createBy?: string
  updateTime?: string
  updateBy?: string
}

export interface ArchiveFile {
  id: number
  volumeId: number
  fileNo: string
  fileTitle: string
  responsible: string
  fileDate: string
  pageCount: number
  pageNo: string
  fileType: string
  storageLocation: string
  remark?: string
  createTime?: string
  createBy?: string
  updateTime?: string
  updateBy?: string
}

export const archiveApi = {
  // 档案类型
  type: {
    page(params: PageRequest & { typeName?: string }): Promise<ApiResponse<PageResponse<ArchiveType>>> {
      return http.get('/api/archiveType/page', { params })
    },
    getById(id: number): Promise<ApiResponse<ArchiveType>> {
      return http.get(`/api/archiveType/${id}`)
    },
    add(data: ArchiveType): Promise<ApiResponse<void>> {
      return http.post('/api/archiveType', data)
    },
    update(data: ArchiveType): Promise<ApiResponse<void>> {
      return http.put('/api/archiveType', data)
    },
    delete(id: number): Promise<ApiResponse<void>> {
      return http.delete(`/api/archiveType/${id}`)
    }
  },
  // 案卷管理
  volume: {
    page(params: PageRequest & {
      volumeNo?: string
      volumeTitle?: string
      typeId?: number
      status?: number
    }): Promise<ApiResponse<PageResponse<ArchiveVolume>>> {
      return http.get('/api/archiveVolume/page', { params })
    },
    getById(id: number): Promise<ApiResponse<ArchiveVolume>> {
      return http.get(`/api/archiveVolume/${id}`)
    },
    add(data: ArchiveVolume): Promise<ApiResponse<void>> {
      return http.post('/api/archiveVolume', data)
    },
    update(data: ArchiveVolume): Promise<ApiResponse<void>> {
      return http.put('/api/archiveVolume', data)
    },
    delete(id: number): Promise<ApiResponse<void>> {
      return http.delete(`/api/archiveVolume/${id}`)
    },
    generateVolumeNo(year: string): Promise<ApiResponse<{ volumeNo: string }>> {
      return http.get('/api/archiveVolume/generateVolumeNo', { params: { year } })
    },
    getFiles(volumeId: number): Promise<ApiResponse<ArchiveFile[]>> {
      return http.get(`/api/archiveVolume/${volumeId}/files`)
    },
    updateFileOrder(volumeId: number, fileIds: number[]): Promise<ApiResponse<void>> {
      return http.put(`/api/archiveVolume/${volumeId}/fileOrder`, { fileIds })
    },
    completeOrganization(volumeId: number): Promise<ApiResponse<void>> {
      return http.put(`/api/archiveVolume/${volumeId}/completeOrganization`)
    }
  },
  // 文件管理
  file: {
    getById(id: number): Promise<ApiResponse<ArchiveFile>> {
      return http.get(`/api/archiveFile/${id}`)
    },
    add(data: ArchiveFile): Promise<ApiResponse<void>> {
      return http.post('/api/archiveFile', data)
    },
    update(data: ArchiveFile): Promise<ApiResponse<void>> {
      return http.put('/api/archiveFile', data)
    },
    delete(id: number): Promise<ApiResponse<void>> {
      return http.delete(`/api/archiveFile/${id}`)
    }
  }
}
