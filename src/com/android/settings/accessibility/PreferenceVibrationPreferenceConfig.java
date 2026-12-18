/*
 * Copyright (C) 2024 The Android Open Source Project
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

package com.android.settings.accessibility;

import android.content.Context;
import android.os.VibrationAttributes;

import com.android.settingslib.utils.HapticFeedbackUtils;

/**
 * Controls haptic feedback for switch and slider preferences in the Settings app. The views use
 * the system haptic feedback API, which applies the user's system vibration settings and intensity.
 */
public class PreferenceVibrationPreferenceConfig extends VibrationPreferenceConfig {

    private static final String PREFERENCE_VIBRATION_SETTING_KEY =
            HapticFeedbackUtils.PREFERENCE_VIBRATION_SETTING;

    public PreferenceVibrationPreferenceConfig(Context context) {
        super(context, PREFERENCE_VIBRATION_SETTING_KEY, VibrationAttributes.USAGE_TOUCH);
    }

    @Override
    public int getDefaultIntensity() {
        // The setting stores a boolean, so use 1 for enabled and 0 for disabled.
        return 1;
    }

    @Override
    public boolean isPreferenceEnabled() {
        // Keep this toggle usable when its own setting is off.
        return isMainVibrationSwitchEnabled(mContentResolver);
    }

    @Override
    public void playVibrationPreview() {
        // The switch's haptic feedback is the preview; avoid playing a second vibration.
    }
}
