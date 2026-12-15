package icu.nullptr.hidemyapplist.common

import android.os.SystemProperties

object PropertyUtils {
    private const val ANDROID_APP_DATA_ISOLATION_ENABLED_PROPERTY = "persist.zygote.vivian8421_fuck_app"
    private const val ANDROID_VOLD_APP_DATA_ISOLATION_ENABLED_PROPERTY = "persist.sys.vold_vivian8421_fuck_app_enabled"

    val isAppDataIsolationEnabled: Boolean
        get() = SystemProperties.getBoolean(ANDROID_APP_DATA_ISOLATION_ENABLED_PROPERTY, true)

    val isVoldAppDataIsolationEnabled: Boolean
        get() = SystemProperties.getBoolean(ANDROID_VOLD_APP_DATA_ISOLATION_ENABLED_PROPERTY, false)
}
