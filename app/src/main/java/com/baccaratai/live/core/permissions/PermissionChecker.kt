package com.baccaratai.live.core.permissions

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat

/** Real, read-only snapshot of what the device currently allows. */
data class SystemStatus(
    val hasCameraHardware: Boolean,
    val cameraGranted: Boolean,
    val overlayGranted: Boolean,
    val notificationsGranted: Boolean,
    val sdkInt: Int,
) {
    /** MediaProjection consent is per-session, so it is never "granted" ahead of time. */
    val missingForLive: List<String>
        get() = buildList {
            if (!notificationsGranted) add("Thông báo (cần cho dịch vụ LIVE chạy nền)")
        }

    val missingForFloating: List<String>
        get() = buildList {
            if (!overlayGranted) add("Hiển thị trên ứng dụng khác")
        }
}

object PermissionChecker {

    fun read(context: Context): SystemStatus = SystemStatus(
        hasCameraHardware = context.packageManager.hasSystemFeature(PackageManager.FEATURE_CAMERA_ANY),
        cameraGranted = isGranted(context, Manifest.permission.CAMERA),
        overlayGranted = Settings.canDrawOverlays(context),
        notificationsGranted = notificationsGranted(context),
        sdkInt = Build.VERSION.SDK_INT,
    )

    fun notificationsNeedRuntimeRequest(): Boolean =
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU

    private fun notificationsGranted(context: Context): Boolean =
        if (notificationsNeedRuntimeRequest()) {
            isGranted(context, Manifest.permission.POST_NOTIFICATIONS)
        } else {
            NotificationManagerCompat.from(context).areNotificationsEnabled()
        }

    private fun isGranted(context: Context, permission: String): Boolean =
        ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED

    /** Opens the system screen where the user decides about "display over other apps". */
    fun overlaySettingsIntent(context: Context): Intent =
        Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:${context.packageName}")
        )

    fun appSettingsIntent(context: Context): Intent =
        Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.parse("package:${context.packageName}")
        )
}
