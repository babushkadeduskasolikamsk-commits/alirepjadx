package io.appmetrica.analytics.coreutils.internal.system;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.impl.C15451a;
import java.util.Collections;
import java.util.List;

/* loaded from: classes5.dex */
public class ConstantDeviceInfo {

    @NonNull
    public static final String APP_PLATFORM = "android";

    /* renamed from: a */
    private static final Object f45778a = new Object();

    /* renamed from: b */
    private static volatile ConstantDeviceInfo f45779b;

    @NonNull
    public final String appPlatform = APP_PLATFORM;
    public final String manufacturer = Build.MANUFACTURER;
    public final String model = Build.MODEL;
    public final String osVersion = Build.VERSION.RELEASE;
    public final int osApiLevel = Build.VERSION.SDK_INT;

    @NonNull
    public final String deviceRootStatus = String.valueOf(RootChecker.isRootedPhone());

    @NonNull
    public final List<String> deviceRootStatusMarkers = Collections.unmodifiableList(new C15451a());

    @VisibleForTesting
    public ConstantDeviceInfo() {
    }

    public static ConstantDeviceInfo getInstance() {
        if (f45779b == null) {
            synchronized (f45778a) {
                try {
                    if (f45779b == null) {
                        f45779b = new ConstantDeviceInfo();
                    }
                } finally {
                }
            }
        }
        return f45779b;
    }
}
