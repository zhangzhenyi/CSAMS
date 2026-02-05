/**
 * 用户相关类型
 */
import type { UserInfo } from './index'

export interface UserState {
  token: string
  userInfo: UserInfo | null
}
