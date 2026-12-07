/*
 * Copyright (C) 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.settings.spa.app.specialaccess

import android.app.AppOpsManager
import android.content.Context
import android.content.pm.ApplicationInfo
import androidx.compose.runtime.Composable
import com.android.settings.R
import com.android.settingslib.spa.lifecycle.collectAsCallbackWithLifecycle
import com.android.settingslib.spaprivileged.model.app.AppOps
import com.android.settingslib.spaprivileged.model.app.AppOpsController
import com.android.settingslib.spaprivileged.model.app.AppRecord
import com.android.settingslib.spaprivileged.template.app.TogglePermissionAppListModel
import com.android.settingslib.spaprivileged.template.app.TogglePermissionAppListProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

object MotionSensorsAppListProvider : TogglePermissionAppListProvider {
    override val permissionType = "MotionSensors"

    override fun createModel(context: Context) = MotionSensorsAppListModel(context)
}

data class MotionSensorsAppRecord(
    override val app: ApplicationInfo,
    val controller: AppOpsController,
) : AppRecord

/** Model for the per-app accelerometer and gyroscope AppOp. */
class MotionSensorsAppListModel(private val context: Context) :
    TogglePermissionAppListModel<MotionSensorsAppRecord> {
    override val pageTitleResId = R.string.motion_sensors_title
    override val switchTitleResId = R.string.allow_motion_sensors
    override val footerResId = R.string.allow_motion_sensors_description

    override fun transformItem(app: ApplicationInfo) = MotionSensorsAppRecord(
        app = app,
        controller = AppOpsController(context, app, APP_OPS),
    )

    override fun filter(
        userIdFlow: Flow<Int>,
        recordListFlow: Flow<List<MotionSensorsAppRecord>>,
    ) = recordListFlow

    @Composable
    override fun isAllowed(record: MotionSensorsAppRecord): () -> Boolean? =
        record.controller.modeFlow.map { mode ->
            mode == AppOpsManager.MODE_ALLOWED || mode == AppOpsManager.MODE_DEFAULT
        }.collectAsCallbackWithLifecycle()

    override fun isChangeable(record: MotionSensorsAppRecord) = true

    override fun setAllowed(record: MotionSensorsAppRecord, newAllowed: Boolean) {
        record.controller.setAllowed(newAllowed)
    }

    private companion object {
        private val APP_OPS = AppOps(
            op = AppOpsManager.OP_READ_MOTION_SENSORS,
            modeForNotAllowed = AppOpsManager.MODE_IGNORED,
        )
    }
}
