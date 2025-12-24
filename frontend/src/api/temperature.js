import axios from 'axios'

const request = axios.create({
    baseURL: 'http://115.190.197.43:8081',
    timeout: 5000
})

export function getCurrentTemperature(deviceId) {
    return request.get('/temperature/current', {
        params: { deviceId }
    })
}

export function getLatestTemperatures(deviceId, limit = 60) {
    return request.get('/temperature/latest', {
        params: { deviceId, limit }
    })
}
