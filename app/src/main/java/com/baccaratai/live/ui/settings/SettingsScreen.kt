package com.baccaratai.live.ui.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.baccaratai.live.data.settings.AppSettings
import com.baccaratai.live.data.settings.FloatingCloseAction
import com.baccaratai.live.data.settings.SettingsRepository
import com.baccaratai.live.ui.components.BackTopBar
import com.baccaratai.live.ui.components.SectionCard
import com.baccaratai.live.ui.theme.AppColors

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val repo = remember { SettingsRepository.get(context) }
    val settings by repo.settings.collectAsStateWithLifecycle()

    Scaffold(
        containerColor = AppColors.Background,
        topBar = { BackTopBar("SETTINGS", onBack) },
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
                Header("SỐ BỘ BÀI TRONG SHOE")
                ChipRow(AppSettings.DECK_OPTIONS, settings.deckCount, { "$it bộ" }) { v ->
                    repo.update { it.copy(deckCount = v) }
                }
            }

            SectionCard {
                Header("TẦN SUẤT PHÂN TÍCH (FPS)")
                ChipRow(AppSettings.FPS_OPTIONS, settings.captureFps, { "$it fps" }) { v ->
                    repo.update { it.copy(captureFps = v) }
                }
                Text(
                    "FPS thấp tiết kiệm pin. 2 fps là đủ để bắt kết quả mỗi ván.",
                    style = MaterialTheme.typography.bodySmall,
                    color = AppColors.TextSecondary,
                )
            }

            SectionCard {
                Header("KHI ĐÓNG CỬA SỔ NỔI")
                FloatingCloseAction.entries.forEach { action ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = settings.floatingCloseAction == action,
                                onClick = { repo.update { it.copy(floatingCloseAction = action) } },
                            ),
                    ) {
                        RadioButton(
                            selected = settings.floatingCloseAction == action,
                            onClick = null,
                            colors = RadioButtonDefaults.colors(selectedColor = AppColors.Gold),
                        )
                        Text(action.label, style = MaterialTheme.typography.bodyMedium, color = AppColors.TextPrimary)
                    }
                }
            }

            SectionCard {
                Header("LƯU Ý")
                Text(
                    "Xác suất được tính theo luật Baccarat và các lá đã xuất hiện trong shoe. " +
                        "Mỗi ván vẫn là ngẫu nhiên; ứng dụng không đảm bảo thắng và không tự đặt cược.",
                    style = MaterialTheme.typography.bodySmall,
                    color = AppColors.TextSecondary,
                )
            }
        }
    }
}

@Composable
private fun Header(text: String) {
    Text(text, style = MaterialTheme.typography.labelLarge, color = AppColors.TextSecondary)
}

@Composable
private fun ChipRow(
    options: List<Int>,
    selected: Int,
    label: (Int) -> String,
    onSelect: (Int) -> Unit,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.horizontalScroll(rememberScrollState()),
    ) {
        options.forEach { v ->
            FilterChip(
                selected = v == selected,
                onClick = { onSelect(v) },
                label = { Text(label(v)) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = AppColors.Gold,
                    selectedLabelColor = AppColors.Background,
                    labelColor = AppColors.TextPrimary,
                ),
            )
        }
    }
}
