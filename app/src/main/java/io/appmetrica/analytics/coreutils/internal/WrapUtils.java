package io.appmetrica.analytics.coreutils.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public class WrapUtils {
    public static long getMillisOrDefault(@Nullable Long l11, @NonNull TimeUnit timeUnit, long j11) {
        return l11 == null ? j11 : timeUnit.toMillis(l11.longValue());
    }

    @NonNull
    public static <T> T getOrDefault(@Nullable T t11, @NonNull T t12) {
        return t11 == null ? t12 : t11;
    }

    @NonNull
    public static String getOrDefaultIfEmpty(@Nullable String str, @NonNull String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    @Nullable
    public static <T> T getOrDefaultNullable(@Nullable T t11, @Nullable T t12) {
        return t11 == null ? t12 : t11;
    }

    @Nullable
    public static String getOrDefaultNullableIfEmpty(@Nullable String str, @Nullable String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    @NonNull
    public static <T> String wrapToTag(@Nullable T t11) {
        return t11 == null ? "<null>" : t11.toString().isEmpty() ? "<empty>" : t11.toString();
    }
}
