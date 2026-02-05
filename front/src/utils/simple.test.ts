import { describe, it, expect } from '@jest/globals'

describe('Simple Test Suite', () => {
  it('should run test 1', () => {
    expect(true).toBe(true)
  })

  it('should run test 2', () => {
    expect(1 + 1).toBe(2)
  })

  it('should run test 3', () => {
    expect('hello').toBe('hello')
  })
})
