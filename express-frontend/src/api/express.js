import request from '@/utils/request'

export function getAllExpress() {
  return request({
    url: '/express/list',
    method: 'get'
  })
}

export function getRecentExpress(limit) {
  return request({
    url: '/express/recent',
    method: 'get',
    params: { limit }
  })
}

export function getExpressById(id) {
  return request({
    url: `/express/${id}`,
    method: 'get'
  })
}

export function addExpress(data) {
  return request({
    url: '/express/add',
    method: 'post',
    data
  })
}

export function pickupExpress(id) {
  return request({
    url: `/express/pickup/${id}`,
    method: 'put'
  })
}

export function searchExpress(keyword) {
  return request({
    url: '/express/search',
    method: 'get',
    params: { keyword }
  })
}

export function getMockExpressData() {
  return request({
    url: '/express/mock',
    method: 'get'
  })
}
