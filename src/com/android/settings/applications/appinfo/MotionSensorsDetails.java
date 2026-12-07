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
package com.android.settings.applications.appinfo;

import static android.app.AppOpsManager.MODE_ALLOWED;
import static android.app.AppOpsManager.MODE_IGNORED;

import android.app.AppOpsManager;
import android.app.settings.SettingsEnums;
import android.os.Bundle;

import androidx.appcompat.app.AlertDialog;
import androidx.preference.Preference;
import androidx.preference.Preference.OnPreferenceChangeListener;
import androidx.preference.TwoStatePreference;

import com.android.settings.R;
import com.android.settings.applications.AppInfoWithHeader;

/** Settings screen for the per-app motion sensor AppOp. */
public class MotionSensorsDetails extends AppInfoWithHeader
        implements OnPreferenceChangeListener {

    private static final String KEY_SWITCH = "motion_sensors_switch";

    private AppOpsManager mAppOpsManager;
    private TwoStatePreference mSwitch;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mAppOpsManager = getActivity().getSystemService(AppOpsManager.class);
        addPreferencesFromResource(R.xml.motion_sensors_permissions_details);
        mSwitch = findPreference(KEY_SWITCH);
        mSwitch.setOnPreferenceChangeListener(this);
    }

    @Override
    public boolean onPreferenceChange(Preference preference, Object newValue) {
        if (preference != mSwitch || mPackageInfo == null) {
            return false;
        }
        final boolean allowed = (Boolean) newValue;
        mAppOpsManager.setMode(AppOpsManager.OP_READ_MOTION_SENSORS,
                mPackageInfo.applicationInfo.uid, mPackageName,
                allowed ? MODE_ALLOWED : MODE_IGNORED);
        refreshUi();
        return true;
    }

    @Override
    protected boolean refreshUi() {
        if (mPackageInfo == null || mPackageInfo.applicationInfo == null) {
            return false;
        }
        final int mode = mAppOpsManager.checkOpNoThrow(
                AppOpsManager.OP_READ_MOTION_SENSORS,
                mPackageInfo.applicationInfo.uid, mPackageName);
        mSwitch.setChecked(mode == MODE_ALLOWED || mode == AppOpsManager.MODE_DEFAULT);
        return true;
    }

    @Override
    protected AlertDialog createDialog(int id, int errorCode) {
        return null;
    }

    @Override
    public int getMetricsCategory() {
        return SettingsEnums.MANAGE_APPLICATIONS;
    }
}
