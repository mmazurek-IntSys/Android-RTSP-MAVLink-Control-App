package com.example.webrtc_wireguard

import kotlinx.coroutines.delay
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress
import kotlin.math.sin

class MavlinkController(
    private val ip: String,
    private val port: Int
) {

    private var isRunning = false

    suspend fun startSending() {
        isRunning = true
        val socket = DatagramSocket()
        val address = InetAddress.getByName(ip)

        var t = 0.0

        while (isRunning) {
            val value = (sin(t) * 1000).toInt()

            val packetData = createFakeMavlinkPacket(value)
            val packet = DatagramPacket(packetData, packetData.size, address, port)

            socket.send(packet)

            t += 0.1
            delay(50)
        }

        socket.close()
    }

    fun stopSending() {
        isRunning = false
    }

    private fun createFakeMavlinkPacket(value: Int): ByteArray {
        return byteArrayOf(
            0xFE.toByte(), // header
            value.toByte()
        )
    }
}