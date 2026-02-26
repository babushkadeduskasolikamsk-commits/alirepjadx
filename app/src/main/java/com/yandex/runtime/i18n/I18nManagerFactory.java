package com.yandex.runtime.i18n;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public class I18nManagerFactory {
    @NonNull
    public static native I18nManager getI18nManagerInstance();

    @NonNull
    public static native String getLocale();

    public static native void setLocale(@Nullable String str);
}
