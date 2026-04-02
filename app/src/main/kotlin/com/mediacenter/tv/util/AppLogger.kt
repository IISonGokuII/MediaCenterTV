package com.mediacenter.tv.util

import android.content.Context
import android.os.Build
import android.os.Environment
import android.util.Log
import java.io.File
import java.io.FileWriter
import java.io.PrintWriter
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.ConcurrentLinkedDeque
import java.util.concurrent.atomic.AtomicBoolean

/**
 * OrbitTV — App-Logger
 *
 * Schreibt alle Log-Einträge sowohl in Logcat als auch in eine
 * Textdatei im Download-Ordner des Geräts:
 *   /sdcard/Download/OrbitTV_log_YYYY-MM-DD.txt
 *
 * Nutzung:
 *   AppLogger.i("TAG", "Nachricht")
 *   AppLogger.e("TAG", "Fehler", exception)
 */
object AppLogger {

    private const val TAG = "OrbitTV"
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private val timeFormat = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())

    private val writeQueue = LinkedBlockingQueue<String>(1000)
    private val recentEntries = ConcurrentLinkedDeque<String>()
    private val isRunning = AtomicBoolean(false)
    private var logFile: File? = null
    private const val RECENT_ENTRY_LIMIT = 200

    // ── Initialisierung ──────────────────────────────────────────────────────

    fun init(context: Context) {
        logFile = getLogFile()
        if (!isRunning.getAndSet(true)) {
            startWriterThread()
        }
        // Sitzungs-Header
        enqueue(buildSessionHeader())
    }

    private fun getLogFile(): File {
        val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
        val orbitDir = File(downloadsDir, "OrbitTV_Logs").also { it.mkdirs() }
        val date = dateFormat.format(Date())
        return File(orbitDir, "OrbitTV_log_$date.txt")
    }

    private fun buildSessionHeader(): String {
        val sep = "═".repeat(70)
        return """
$sep
  OrbitTV — Log-Session gestartet
  Datum:   ${SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())}
  Gerät:   ${Build.MODEL} (${Build.MANUFACTURER})
  Android: ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})
  Board:   ${Build.BOARD}
  ABI:     ${Build.SUPPORTED_ABIS.firstOrNull() ?: "unbekannt"}
$sep
        """.trimIndent()
    }

    // ── Öffentliche Log-Methoden ─────────────────────────────────────────────

    fun v(tag: String, msg: String) = log("VERBOSE", tag, msg)
    fun d(tag: String, msg: String) = log("DEBUG",   tag, msg)
    fun i(tag: String, msg: String) = log("INFO",    tag, msg)
    fun w(tag: String, msg: String, t: Throwable? = null) = log("WARN",  tag, msg, t)
    fun e(tag: String, msg: String, t: Throwable? = null) = log("ERROR", tag, msg, t)

    // ── Interne Log-Logik ────────────────────────────────────────────────────

    private fun log(level: String, tag: String, msg: String, t: Throwable? = null) {
        val time = timeFormat.format(Date())
        val line = "[$time] [$level] [$tag] $msg"

        // Logcat
        when (level) {
            "VERBOSE" -> Log.v(TAG, "[$tag] $msg", t)
            "DEBUG"   -> Log.d(TAG, "[$tag] $msg", t)
            "INFO"    -> Log.i(TAG, "[$tag] $msg", t)
            "WARN"    -> Log.w(TAG, "[$tag] $msg", t)
            "ERROR"   -> Log.e(TAG, "[$tag] $msg", t)
        }

        // Datei
        val sb = StringBuilder(line)
        if (t != null) {
            sb.append("\n")
            sb.append(t.stackTraceToString())
        }
        enqueue(sb.toString())
    }

    private fun enqueue(line: String) {
        writeQueue.offer(line)
        recentEntries.addLast(line)
        while (recentEntries.size > RECENT_ENTRY_LIMIT) {
            recentEntries.pollFirst()
        }
    }

    fun recentEntriesSnapshot(limit: Int = 80): List<String> =
        recentEntries.toList().takeLast(limit.coerceAtLeast(1))

    private fun startWriterThread() {
        Thread({
            while (isRunning.get() || writeQueue.isNotEmpty()) {
                try {
                    val line = writeQueue.poll(500, java.util.concurrent.TimeUnit.MILLISECONDS)
                    if (line != null) {
                        writeToFile(line)
                    }
                } catch (_: InterruptedException) { }
            }
        }, "OrbitTV-Logger").apply {
            isDaemon = true
            start()
        }
    }

    private fun writeToFile(line: String) {
        try {
            val file = logFile ?: return
            FileWriter(file, true).use { fw ->
                fw.write(line)
                fw.write("\n")
            }
        } catch (e: Exception) {
            Log.e(TAG, "Log-Datei-Schreibfehler: ${e.message}")
        }
    }

    fun flush() {
        while (writeQueue.isNotEmpty()) {
            Thread.sleep(50)
        }
    }

    fun getLogFilePath(): String = logFile?.absolutePath ?: "nicht initialisiert"
}
