package com.baccaratai.live.ui.history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.baccaratai.live.ui.components.AppLogo
import com.baccaratai.live.ui.components.BackTopBar
import com.baccaratai.live.ui.theme.AppColors

/** Empty state only: no fake rounds. Room-backed sessions arrive in a later phase. */
@Composable
fun HistoryScreen(onBack: () -> Unit) {
    Scaffold(
        containerColor = AppColors.Background,
        topBar = { BackTopBar("HISTORY", onBack) },
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        ) {
            AppLogo(72.dp)
            Text("Chưa có phiên nào", style = MaterialTheme.typography.titleLarge, color = AppColors.TextPrimary)
            Text(
                "Lịch sử phiên, ván, lá bài và xác suất sẽ được lưu bằng Room Database " +
                    "khi phiên LIVE đầu tiên chạy thật.",
                style = MaterialTheme.typography.bodyMedium,
                color = AppColors.TextSecondary,
                textAlign = TextAlign.Center,
            )
        }
    }
}
