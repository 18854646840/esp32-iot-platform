import network
import time

WIFI_SSID = "OnePlus13"
WIFI_PASSWORD = "a8796364"

def connect_wifi():
    wlan = network.WLAN(network.STA_IF)
    wlan.active(True)

    if not wlan.isconnected():
        print("Connecting to WiFi...")
        wlan.connect(WIFI_SSID, WIFI_PASSWORD)

        retry = 0
        while not wlan.isconnected():
            time.sleep(1)
            retry += 1
            if retry > 15:
                print("WiFi connect failed, rebooting...")
                time.sleep(2)
                import machine
                machine.reset()

    print("WiFi connected:", wlan.ifconfig())
    return wlan

connect_wifi()
