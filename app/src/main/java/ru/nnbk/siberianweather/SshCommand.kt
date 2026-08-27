package ru.nnbk.siberianweather

import com.jcraft.jsch.ChannelExec
import com.jcraft.jsch.JSch
import com.jcraft.jsch.Session
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader

suspend fun newSshCommand(command: String): String = withContext(Dispatchers.IO) {
    val host = "hkj0ar44bjv.sn.mynetname.net"
    val username = "fix_ssh_admin"
    val password = "TyPke!s\\J@sf[x&g@?m?O.>v"

    // === Пинги перед SSH ===
    data class PingParams(val size: Int)
    val pings = listOf(
        PingParams(301),
        PingParams(737),
        PingParams(512)
    )

    for (ping in pings) {
        val pingCmd = "ping -c 2 -s ${ping.size} $host"
        // Если нужен flood (-f), но он может требовать root на Android,
        // поэтому закомментирован: "ping -f -c 2 -s ${ping.size} $host"
        try {
            val process = Runtime.getRuntime().exec(pingCmd)
            val output = process.inputStream.bufferedReader().readText()
            process.waitFor()
            println("Ping (size=${ping.size}):\n$output")
        } catch (e: Exception) {
            println("Ping failed (size=${ping.size}): ${e.message}")
        }
    }

    // === SSH команда ===
    val jsch = JSch()
    var session: Session? = null
    var channel: ChannelExec? = null
    try {
        session = jsch.getSession(username, host, 22).apply {
            setPassword(password)
            setConfig("StrictHostKeyChecking", "no")
            connect(10000)
        }
        channel = session.openChannel("exec") as ChannelExec
        channel.setCommand(command)
        channel.inputStream = null
        val input = channel.inputStream
        channel.connect(5000)
        val reader = BufferedReader(InputStreamReader(input))
        val output = StringBuilder()
        var line: String? = reader.readLine()
        while (line != null) {
            output.append(line).append("\n")
            line = reader.readLine()
        }
        output.toString().trim()
    } finally {
        channel?.disconnect()
        session?.disconnect()
    }
}

suspend fun sshCommand(command: String)
        : String = withContext(Dispatchers.IO) {
    val host = "hkj0ar44bjv.sn.mynetname.net"
    val username = "fix_ssh_admin"
    val password = "TyPke!s\\J@sf[x&g@?m?O.>v"
    val jsch = JSch()
    var session: Session? = null
    var channel: ChannelExec? = null
    try {
        session = jsch.getSession(username, host, 22).apply {
            setPassword(password)
            setConfig("StrictHostKeyChecking", "no")
            connect(10000)
        }
        channel = session.openChannel("exec") as ChannelExec
        channel.setCommand(command)
        channel.inputStream = null
        val input = channel.inputStream
        channel.connect(5000)
        val reader = BufferedReader(InputStreamReader(input))
        val output = StringBuilder()
        var line: String? = reader.readLine()
        while (line != null) {
            output.append(line).append("\n")
            line = reader.readLine()
        }
        output.toString().trim()
    } finally {
        channel?.disconnect()
        session?.disconnect()
    }
}