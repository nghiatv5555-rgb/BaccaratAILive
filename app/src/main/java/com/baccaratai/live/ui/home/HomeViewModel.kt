package com.baccaratai.live.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.baccaratai.live.core.permissions.PermissionChecker
import com.baccaratai.live.core.permissions.SystemStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val _status = MutableStateFlow(PermissionChecker.read(application))
    val status: StateFlow<SystemStatus> = _status.asStateFlow()

    /** Called on every resume, so returning from system settings shows the new state. */
    fun refresh() {
        _status.value = PermissionChecker.read(getApplication())
    }
}
