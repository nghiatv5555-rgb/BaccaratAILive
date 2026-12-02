package com.baccaratai.live.ui.home

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.baccaratai.live.BuildConfig
import com.baccaratai.live.core.permissions.PermissionChecker
import com.baccaratai.live.core.permissions.SystemStatus
import com.baccaratai.live.ui.components.AppLogo
import com.baccaratai.live.ui.components.SectionCard
import com.baccaratai.live.ui.components.StatusLevel
import com.baccaratai.live.ui.components.StatusRow
import com.baccaratai.live.ui.theme.AppColors
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    onStartLive: () -> Unit,
    onHistory: () -> Unit,
    onSettings: () -> Unit,
    vm: HomeViewModel = viewModel(),
) {
    val context = LocalContext.current
    val status by vm.status.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { vm.refresh() }

    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        vm.refresh()
    }
    val notifLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        vm.refresh()
    }

    fun requestNotifications() {
        if (PermissionChecker.notificationsNeedRuntimeRequest()) {
            notifLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            context.startActivity(PermissionChecker.appSettingsIntent(context))
        }
    }

    Scaffold(
        containerColor = AppColors.Background,
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Header(status)

            StatusCard(
                status = status,
                onGrantCamera = { cameraLauncher.launch(Manifest.permission.CAMERA) },
                onGrantOverlay = { context.startActivity(PermissionChecker.overlaySettingsIntent(context)) },
                onGrantNotifications = { requestNotifications() },
            )

            StartLiveButton(onClick = onStartLive)

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                SecondaryTile(
                    label = "FLOATING\nWINDOW",
                    icon = Icons.Filled.Share,
                    modifier = Modifier.weight(1f),
                ) {
                    if (!status.overlayGranted) {
                        context.startActivity(PermissionChecker.overlaySettingsIntent(context))
                    } else {
                        scope.launch {
                            snackbar.showSnackbar("Đã có quyền overlay. Cửa sổ nổi sẽ được bật ở Đợt 2.")
                        }
                    }
                }
                SecondaryTile("HISTORY", Icons.AutoMirrored.Filled.List, Modifier.weight(1f), onHistory)
                SecondaryTile("SETTINGS", Icons.Filled.Settings, Modifier.weight(1f), onSettings)
            }

            Text(
                "Ứng dụng chỉ hiển thị phân tích và xác suất toán học. Không tự đặt cược, " +
                    "không thu thập tài khoản, không đảm bảo kết quả.",
                style = MaterialTheme.typography.bodySmall,
                color = AppColors.TextSecondary,
                textAlign = TextAlign.Center,
            )
            Text(
                "v${BuildConfig.VERSION_NAME} · Đợt 1",
                style = MaterialTheme.typography.bodySmall,
                color = AppColors.Outline,
            )
        }
    }
}

@Composable
private fun Header(status: SystemStatus) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        AppLogo(96.dp)
        Spacer(Modifier.height(12.dp))
        Text(
            "BACCARAT AI LIVE",
            style = MaterialTheme.typography.headlineMedium,
            color = AppColors.Gold,
        )
        Spacer(Modifier.height(6.dp))
        val ready = status.missingForLive.isEmpty()
        Text(
            if (ready) "● Hệ thống sẵn sàng" else "● Cần cấp thêm quyền",
            style = MaterialTheme.typography.bodyMedium,
            color = if (ready) AppColors.Ok else AppColors.Warn,
        )
    }
}

@Composable
private fun StatusCard(
    status: SystemStatus,
    onGrantCamera: () -> Unit,
    onGrantOverlay: () -> Unit,
    onGrantNotifications: () -> Unit,
) {
    SectionCard {
        Text("TRẠNG THÁI HỆ THỐNG", style = MaterialTheme.typography.labelLarge, color = AppColors.TextSecondary)

        StatusRow(
            label = "Android",
            value = "API ${status.sdkInt}" + if (status.sdkInt >= 34) " · hỗ trợ đầy đủ FGS mediaProjection" else "",
            level = StatusLevel.OK,
        )

        val (camText, camLevel) = when {
            !status.hasCameraHardware -> "Thiết bị không có camera" to StatusLevel.BAD
            status.cameraGranted -> "Đã cấp quyền" to StatusLevel.OK
            else -> "Chưa cấp quyền (chỉ cần khi dùng Camera Live)" to StatusLevel.WARN
        }
        StatusRow("Camera", camText, camLevel, action = grantAction(status.hasCameraHardware && !status.cameraGranted, onGrantCamera))

        StatusRow(
            "Quyền cửa sổ nổi (overlay)",
            if (status.overlayGranted) "Đã cấp quyền" else "Chưa cấp quyền",
            if (status.overlayGranted) StatusLevel.OK else StatusLevel.WARN,
            action = grantAction(!status.overlayGranted, onGrantOverlay),
        )

        StatusRow(
            "Thông báo",
            if (status.notificationsGranted) "Đã bật" else "Chưa bật (cần cho phiên LIVE chạy nền)",
            if (status.notificationsGranted) StatusLevel.OK else StatusLevel.WARN,
            action = grantAction(!status.notificationsGranted, onGrantNotifications),
        )

        StatusRow(
            "Chia sẻ màn hình",
            "Hỏi mỗi lần bấm START LIVE (quy định của Android)",
            StatusLevel.NEUTRAL,
        )
    }
}

private fun grantAction(show: Boolean, onClick: () -> Unit): (@Composable () -> Unit)? {
    if (!show) return null
    val action: @Composable () -> Unit = {
    TextButton(onClick = onClick) {
        Text(
            "CẤP QUYỀN",
            color = AppColors.Gold,
            fontWeight = FontWeight.Bold
        )
    }
}
return action
        TextButton(onClick = onClick) { Text("CẤP QUYỀN", color = AppColors.Gold, fontWeight = FontWeight.Bold) }
    }
}

@Composable
private fun StartLiveButton(onClick: () -> Unit) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.horizontalGradient(listOf(AppColors.GoldDark, AppColors.Gold, AppColors.GoldLight)))
            .clickable(onClick = onClick),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = AppColors.Background, modifier = Modifier.size(40.dp))
            Spacer(Modifier.width(8.dp))
            Text(
                "START LIVE",
                color = AppColors.Background,
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp,
            )
        }
    }
}

@Composable
private fun SecondaryTile(label: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .height(96.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(AppColors.Surface)
            .border(1.dp, AppColors.Outline, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .padding(8.dp),
    ) {
        Icon(icon, contentDescription = null, tint = AppColors.Gold, modifier = Modifier.size(26.dp))
        Spacer(Modifier.height(6.dp))
        Text(
            label,
            style = MaterialTheme.typography.labelLarge,
            fontSize = 11.sp,
            color = AppColors.TextPrimary,
            textAlign = TextAlign.Center,
        )
    }
}
