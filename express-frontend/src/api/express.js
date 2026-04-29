import request from '@/utils/request'

export function getRecentExpress(limit) {
  return request({
    url: '/express/recent',
    method: 'get',
    params: { limit }
  })
}

export function getMockExpressData() {
  return request({
    url: '/express/mock',
    method: 'get'
  })
}