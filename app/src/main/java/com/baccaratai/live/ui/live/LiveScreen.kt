package com.baccaratai.live.ui.live

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.baccaratai.live.ui.components.BackTopBar
import com.baccaratai.live.ui.components.SectionCard
import com.baccaratai.live.ui.components.StatusLevel
import com.baccaratai.live.ui.components.StatusRow
import com.baccaratai.live.ui.theme.AppColors

/**
 * Phase 1: shows the START LIVE flow and how-to.
 * Phase 2 wires MediaProjection consent + foreground service here.
 */
@Composable
fun LiveScreen(onBack: () -> Unit) {
    Scaffold(
        containerColor = AppColors.Background,
        topBar = { BackTopBar("LIVE", onBack) },
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SectionCard {
                Text("QUY TRÌNH START LIVE", style = MaterialTheme.typography.labelLarge, color = AppColors.TextSecondary)
                val steps = listOf(
                    "Kiểm tra quyền cần thiết" to StatusLevel.OK,
                    "Xin quyền chia sẻ màn hình (MediaProjection)" to StatusLevel.NEUTRAL,
                    "Hiển thị hướng dẫn sử dụng" to StatusLevel.OK,
                    "Khởi động phiên phân tích (Foreground Service)" to StatusLevel.NEUTRAL,
                    "Nhận frame màn hình đã chia sẻ" to StatusLevel.NEUTRAL,
                    "Phát hiện bàn Baccarat" to StatusLevel.NEUTRAL,
                )
                steps.forEachIndexed { i, (text, level) ->
                    StatusRow(
                        "${i + 1}. $text",
                        if (level == StatusLevel.OK) "Có trong Đợt 1" else "Đợt 2–3",
                        level,
                    )
                }
            }

            SectionCard {
                Text("HƯỚNG DẪN", style = MaterialTheme.typography.labelLarge, color = AppColors.TextSecondary)
                Text(
                    "• Khi bấm START LIVE, Android sẽ hỏi bạn có cho phép chia sẻ màn hình không. " +
                        "Bạn có thể từ chối bất cứ lúc nào.\n" +
                        "• Trên Android 14+, bạn có thể chọn chia sẻ toàn màn hình hoặc một ứng dụng. " +
                        "Không phải máy nào cũng cho chọn riêng một tab Chrome.\n" +
                        "• Ứng dụng có nội dung được bảo vệ (FLAG_SECURE) sẽ hiện màn hình đen — " +
                        "ứng dụng không vượt qua cơ chế này.\n" +
                        "• Có thể dừng chia sẻ từ thanh thông báo hoặc nút STOP trên cửa sổ nổi.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppColors.TextPrimary,
                )
            }

            Text(
                "Chia sẻ màn hình và phân tích trực tiếp sẽ được kích hoạt ở Đợt 2.",
                style = MaterialTheme.typography.bodyMedium,
                color = AppColors.Warn,
            )
        }
    }
}
