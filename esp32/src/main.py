import time
import ujson
import urequests

import ds18x20
import onewire
from machine import Pin

DEVICE_ID = "esp32-001"
SERVER_URL = "http://115.190.197.43:8081/temperature/insert"

# ===== DS18B20 初始化 =====
ds_pin = Pin(13)
ds = ds18x20.DS18X20(onewire.OneWire(ds_pin))

roms = ds.scan()
if not roms:
    raise Exception("未发现 DS18B20 设备")

print("发现 DS18B20:", roms)
rom = roms[0]   # 只用第一个

def read_temperature():
    ds.convert_temp()
    time.sleep_ms(750)   # DS18B20 转换时间（必须）
    temp = ds.read_temp(rom)
    return round(temp, 2)

# ===== 主循环 =====
while True:
    resp = None
    try:
        temp = read_temperature()

        data = {
            "deviceId": DEVICE_ID,
            "temperature": temp
        }

        print("Sending:", data)

        resp = urequests.post(
            SERVER_URL,
            headers={"Content-Type": "application/json"},
            data=ujson.dumps(data)
        )

        print("Response:", resp.status_code)

    except Exception as e:
        print("Error:", e)

    finally:
        if resp:
            resp.close()

    time.sleep(1)
