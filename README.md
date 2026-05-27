# 🚀 Android RTSP + MAVLink Control App

This project is an Android application written in Kotlin that:

- 📡 Streams ultra-low latency RTSP video using VLC
- 🎮 Sends MAVLink-like UDP control packets over a VPN (e.g., WireGuard)
- ⚡ Uses Coroutines for asynchronous control loops

![UML Diagram](docs/uml-diagram.png)

---

## 🧱 Architecture

The application is split into two main components:

### 1. Video Streaming
- Powered by **LibVLC**
- RTSP stream with minimal latency configuration
- Rendered using `VLCVideoLayout`

### 2. MAVLink Control
- UDP-based communication
- Runs in a coroutine loop
- Sends periodic control signals (simulated)

---

## 📱 Overview

This project is an Android application that combines:

- 📡 **Ultra-low latency RTSP video streaming** (via VLC)
- 🎮 **Real-time MAVLink-like control over UDP**
- 🔐 Designed for **VPN environments (e.g. WireGuard)**
---

## ⚙️ Requirements

- Android Studio Hedgehog or newer
- Min SDK: 24+
- Kotlin
- Internet permission

---

## 📦 Dependencies

```kotlin
implementation("org.videolan.android:libvlc-all:3.6.0")
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
```

## How It Works
App starts and initializes VLC

Connects to RTSP stream:

```
rtsp://10.0.0.3:8554/stream
```
User can toggle control:
ON → sends UDP MAVLink packets
OFF → stops sending

### 🔌 Networking
Video: RTSP over UDP
Control: UDP packets (MAVLink-style)
Designed for VPN environments (e.g., WireGuard)

### 🛠️ Customization

You can modify:

IP address (robotIp)
Ports (14550, 8554)
Control signal logic (sin() wave → real joystick input)

### ⚠️ Notes
MAVLink implementation here is simplified (mocked packet)
For real usage, integrate a full MAVLink library
Ensure low latency network conditions

### 📜 License
MIT License
