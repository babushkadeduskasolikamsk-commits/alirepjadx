package p005a1;

import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import androidx.camera.core.impl.Config;
import kotlin.jvm.internal.Intrinsics;
import p800z0.C23288a;

/* renamed from: a1.b */
/* loaded from: classes3.dex */
public final class C0042b {

    /* renamed from: a */
    public static final C0042b f65a = new C0042b();

    /* renamed from: a */
    public static final void m89a(C23288a.a options, Config.OptionPriority priority) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (Build.VERSION.SDK_INT >= 34) {
            options.m73679g(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1, priority);
        }
    }
}
