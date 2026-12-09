package com.kaushalpanjee.core.util


import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import com.google.gson.GsonBuilder
import java.io.PrintWriter
import java.io.StringWriter

object AadhaarDebugHelper {

    private val logs = StringBuilder()

    private val gson = GsonBuilder()
        .setPrettyPrinting()
        .create()

    @Synchronized
    fun clear() {
        logs.clear()
        logs.appendLine("========== AADHAAR DEBUG START ==========")
        logs.appendLine("Time: ${java.text.SimpleDateFormat(
            "dd-MM-yyyy HH:mm:ss",
            java.util.Locale.getDefault()
        ).format(java.util.Date())}")
    }

    @Synchronized
    fun log(step: String, message: String) {
        logs.appendLine()
        logs.appendLine("========== $step ==========")
        logs.appendLine(message)
    }

    @Synchronized
    fun logObject(step: String, value: Any?) {
        logs.appendLine()
        logs.appendLine("========== $step ==========")
        logs.appendLine(
            try {
                gson.toJson(value)
            } catch (e: Exception) {
                "Unable to convert object: ${e.message}"
            }
        )
    }

    @Synchronized
    fun logException(step: String, throwable: Throwable) {
        val writer = StringWriter()
        throwable.printStackTrace(PrintWriter(writer))

        logs.appendLine()
        logs.appendLine("========== EXCEPTION: $step ==========")
        logs.appendLine("Type: ${throwable.javaClass.name}")
        logs.appendLine("Message: ${throwable.message}")
        logs.appendLine("Stacktrace:")
        logs.appendLine(writer.toString())

        var cause = throwable.cause
        var count = 1

        while (cause != null && count <= 5) {
            logs.appendLine("Cause $count: ${cause.javaClass.name}")
            logs.appendLine("Cause Message: ${cause.message}")
            cause = cause.cause
            count++
        }
    }

    @Synchronized
    fun copyToClipboard(context: Context) {
        val clipboard = context.getSystemService(
            Context.CLIPBOARD_SERVICE
        ) as ClipboardManager

        clipboard.setPrimaryClip(
            ClipData.newPlainText(
                "Aadhaar Debug Log",
                logs.toString()
            )
        )

        Toast.makeText(
            context,
            "Aadhaar debug log copied",
            Toast.LENGTH_LONG
        ).show()
    }

    @Synchronized
    fun getLogs(): String = logs.toString()
}
