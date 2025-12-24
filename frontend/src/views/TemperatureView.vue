<template>
  <div style="padding: 20px">
    <h2>设备 {{ deviceId }}</h2>

    <!-- 实时温度 -->
    <div style="font-size: 36px; margin: 20px 0">
      当前温度：
      <span style="color: #409EFF">{{ currentTemp }} ℃</span>
    </div>

    <!-- 折线图 -->
    <div ref="chartRef" style="width: 100%; height: 400px"></div>
  </div>
</template>

<script setup>
import { ref, onMounted, onBeforeUnmount } from 'vue'
import * as echarts from 'echarts'
import { getCurrentTemperature, getLatestTemperatures } from '@/api/temperature'

const deviceId = 'esp32-001'

const currentTemp = ref('--')
const chartRef = ref(null)
let chart = null
let timer = null

async function loadCurrent() {
  const res = await getCurrentTemperature(deviceId)
  currentTemp.value = res.data.temperature
}

async function loadChart() {
  const res = await getLatestTemperatures(deviceId, 60)
  const list = res.data

  const times = list.map(i => i.reportTime)
  const temps = list.map(i => i.temperature)

  chart.setOption({
    xAxis: { type: 'category', data: times },
    yAxis: { type: 'value', name: '℃' },
    series: [
      {
        type: 'line',
        data: temps,
        smooth: true
      }
    ]
  })
}

onMounted(async () => {
  chart = echarts.init(chartRef.value)

  await loadCurrent()
  await loadChart()

  // 每 2 秒刷新
  timer = setInterval(() => {
    loadCurrent()
    loadChart()
  }, 2000)
})

onBeforeUnmount(() => {
  timer && clearInterval(timer)
  chart && chart.dispose()
})
</script>
