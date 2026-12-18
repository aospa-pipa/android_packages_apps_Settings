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

package com.android.settings.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.SwitchPreferenceCompat;

import com.android.settingslib.utils.HapticFeedbackUtils;

/** A Settings switch preference that follows the user's haptic feedback settings. */
public class SettingsSwitchPreference extends SwitchPreferenceCompat {

    @Nullable private View mSwitchView;

    public SettingsSwitchPreference(Context context, AttributeSet attrs, int defStyleAttr,
            int defStyleRes) {
        super(context, attrs, defStyleAttr != 0 ? defStyleAttr
                : androidx.preference.R.attr.switchPreferenceCompatStyle, defStyleRes);
    }

    public SettingsSwitchPreference(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public SettingsSwitchPreference(Context context, AttributeSet attrs) {
        this(context, attrs, androidx.preference.R.attr.switchPreferenceCompatStyle);
    }

    public SettingsSwitchPreference(Context context) {
        this(context, null);
    }

    @Override
    public void onBindViewHolder(PreferenceViewHolder holder) {
        super.onBindViewHolder(holder);
        final View switchView = holder.findViewById(androidx.preference.R.id.switchWidget);
        mSwitchView = switchView;
    }

    @Override
    protected void onClick() {
        final boolean wasChecked = isChecked();
        final boolean hapticsWereEnabled = mSwitchView != null
                && HapticFeedbackUtils.isPreferenceVibrationEnabled(mSwitchView.getContext());
        super.onClick();
        if (wasChecked != isChecked() && mSwitchView != null) {
            HapticFeedbackUtils.performToggleFeedback(mSwitchView, hapticsWereEnabled);
        }
    }
}
