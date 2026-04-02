package com.mediacenter.tv.util

import android.content.Context
import android.os.Build
import android.os.Environment
import java.io.File
import java.io.FileWriter
import java.text.SimpleDateFormat
import java.util.*

/**
 * OrbitTV — Crash-Logger
 *
 * Fängt alle unbehandelten Exceptions ab und speichert einen
 * vollständigen Crash-Report als Textdatei:
 *   /sdcard/Download/OrbitTV_Logs/OrbitTV_crash_YYYY-MM-DD_HH-mm-ss.txt
 *
 * Einrichten: CrashLogger.install(context) in Application.onCreate()
 */
object CrashLogger : Thread.UncaughtExceptionHandler {

    private var defaultHandler: Thread.UncaughtExceptionHandler? = null
    private var appContext: Context? = null

    fun install(context: Context) {
        appContext = context.applicationContext
        defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler(this)
        AppLogger.i("CrashLogger", "Crash-Logger aktiv — Logs: ${getCrashDir()?.absolutePath}")
    }

    override fun uncaughtException(thread: Thread, throwable: Throwable) {
        try {
            val report = buildCrashReport(thread, throwable)
            saveCrashReport(report)
            AppLogger.e("CrashLogger", "APP CRASH auf Thread '${thread.name}'", throwable)
            AppLogger.flush()
        } catch (e: Exception) {
            // Niemals eine Exception im Exception-Handler werfen
        } finally {
            // An Standard-Handler weiterleiten (zeigt ggf. System-Dialog)
            defaultHandler?.uncaughtException(thread, throwable)
        }
    }

    // ── Crash-Report aufbauen ─────────────────────────────────────────────────

    private fun buildCrashReport(thread: Thread, throwable: Throwable): String {
        val ts = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())
        val sep = "═".repeat(70)
        val sb = StringBuilder()

        sb.appendLine(sep)
        sb.appendLine("  OrbitTV — CRASH REPORT")
        sb.appendLine("  Zeitpunkt : $ts")
        sb.appendLine(sep)
        sb.appendLine()

        // Geräteinformationen
        sb.appendLine("── GERÄT ────────────────────────────────────────────────────────────")
        sb.appendLine("  Hersteller  : ${Build.MANUFACTURER}")
        sb.appendLine("  Modell      : ${Build.MODEL}")
        sb.appendLine("  Gerät       : ${Build.DEVICE}")
        sb.appendLine("  Board       : ${Build.BOARD}")
        sb.appendLine("  Android     : ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})")
        sb.appendLine("  ABI         : ${Build.SUPPORTED_ABIS.joinToString(", ")}")
        sb.appendLine("  Fingerprint : ${Build.FINGERPRINT}")
        sb.appendLine()

        // App-Informationen
        sb.appendLine("── APP ──────────────────────────────────────────────────────────────")
        try {
            val ctx = appContext
            if (ctx != null) {
                val pi = ctx.packageManager.getPackageInfo(ctx.packageName, 0)
                sb.appendLine("  Package     : ${ctx.packageName}")
                sb.appendLine("  Version     : ${pi.versionName} (${pi.longVersionCode})")
            }
        } catch (e: Exception) {
            sb.appendLine("  (Package-Info nicht verfügbar)")
        }
        sb.appendLine()

        // Thread-Informationen
        sb.appendLine("── THREAD ───────────────────────────────────────────────────────────")
        sb.appendLine("  Name        : ${thread.name}")
        sb.appendLine("  ID          : ${thread.id}")
        sb.appendLine("  Priorität   : ${thread.priority}")
        sb.appendLine("  Daemon      : ${thread.isDaemon}")
        sb.appendLine()

        // Exception-Details
        sb.appendLine("── EXCEPTION ────────────────────────────────────────────────────────")
        sb.appendLine("  Klasse      : ${throwable.javaClass.name}")
        sb.appendLine("  Meldung     : ${throwable.message ?: "(keine Meldung)"}")
        sb.appendLine()

        // Vollständiger Stack-Trace
        sb.appendLine("── STACK TRACE ──────────────────────────────────────────────────────")
        sb.appendLine(throwable.stackTraceToString())

        // Cause-Chain
        var cause = throwable.cause
        var depth = 1
        while (cause != null && depth <= 10) {
            sb.appendLine("── CAUSED BY ($depth) ─────────────────────────────────────────────────")
            sb.appendLine("  Klasse  : ${cause.javaClass.name}")
            sb.appendLine("  Meldung : ${cause.message ?: "(keine)"}")
            sb.appendLine(cause.stackTraceToString())
            cause = cause.cause
            depth++
        }

        // Alle Threads (Snapshot)
        sb.appendLine("── ALLE THREADS ─────────────────────────────────────────────────────")
        Thread.getAllStackTraces().entries
            .sortedBy { it.key.name }
            .forEach { (t, frames) ->
                sb.appendLine("  [${t.name}] (${t.state})")
                frames.take(8).forEach { frame ->
                    sb.appendLine("    at $frame")
                }
            }

        sb.appendLine()
        sb.appendLine("── LETZTE LOG-EINTRAEGE ─────────────────────────────────────────────")
        AppLogger.recentEntriesSnapshot(120).forEach { entry ->
            sb.appendLine(entry)
        }

        sb.appendLine()
        sb.appendLine(sep)
        sb.appendLine("  Ende des Crash-Reports")
        sb.appendLine(sep)

        return sb.toString()
    }

    // ── Datei speichern ───────────────────────────────────────────────────────

    private fun saveCrashReport(report: String) {
        val dir = getCrashDir() ?: return
        val ts = SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.getDefault()).format(Date())
        val file = File(dir, "OrbitTV_crash_$ts.txt")
        try {
            FileWriter(file).use { it.write(report) }
        } catch (e: Exception) {
            // Stiller Fehlschlag — wir sind im Crash-Handler
        }
    }

    private fun getCrashDir(): File? {
        return try {
            val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            File(downloadsDir, "OrbitTV_Logs").also { it.mkdirs() }
        } catch (e: Exception) {
            null
        }
    }
}
