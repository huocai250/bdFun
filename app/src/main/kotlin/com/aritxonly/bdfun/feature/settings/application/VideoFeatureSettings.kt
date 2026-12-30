package com.aritxonly.bdfun.feature.settings.application

import com.aritxonly.bdfun.core.domain.SettingsPreferences
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/**
 * 视频详情/竖屏/画中画的四个功能开关（默认开启）。
 *
 * 单独放一个文件，避免 PlaybackSettingsStateHolder 超过 400 行的尺寸门槛。
 */
internal class VideoFeatureSettings(
    prefs: SettingsPreferences,
    cell: (String, Boolean) -> SettingsCell<Boolean>,
) {
    val portraitClearScreen: ReadWriteProperty<Any?, Boolean> =
        flag(prefs, cell, "portraitClearScreenState", "portrait_clear_screen")
    val contentDeclaration: ReadWriteProperty<Any?, Boolean> =
        flag(prefs, cell, "showContentDeclarationState", "show_content_declaration")
    val jointStaff: ReadWriteProperty<Any?, Boolean> =
        flag(prefs, cell, "showJointStaffState", "show_joint_staff")
    val pipPlayPause: ReadWriteProperty<Any?, Boolean> =
        flag(prefs, cell, "pipPlayPauseActionState", "pip_play_pause_action")

    private fun flag(
        prefs: SettingsPreferences,
        cell: (String, Boolean) -> SettingsCell<Boolean>,
        stateKey: String,
        prefKey: String,
    ): ReadWriteProperty<Any?, Boolean> {
        val state = cell(stateKey, prefs.getBoolean(prefKey, true))
        return object : ReadWriteProperty<Any?, Boolean> {
            override fun getValue(thisRef: Any?, property: KProperty<*>): Boolean = state.value
            override fun setValue(thisRef: Any?, property: KProperty<*>, value: Boolean) {
                state.value = value
                prefs.edit().putBoolean(prefKey, value).apply()
            }
        }
    }
}
