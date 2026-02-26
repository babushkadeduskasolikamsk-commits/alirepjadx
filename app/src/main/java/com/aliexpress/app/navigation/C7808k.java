package com.aliexpress.app.navigation;

import android.app.Application;
import android.content.ComponentName;
import android.os.Build;
import com.aliexpress.module.navigation.DispatcherActivity;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;

/* renamed from: com.aliexpress.app.navigation.k */
/* loaded from: classes.dex */
public final class C7808k {

    /* renamed from: a */
    public static final C7808k f23939a = new C7808k();

    /* renamed from: a */
    public static final void m29389a(Application application) {
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(application, "application");
        C7810m.f23940a.m29392b(application);
        boolean z11 = false;
        boolean z12 = C17759a.m57808F0() && Build.VERSION.SDK_INT >= 31;
        if (z12) {
            i11 = 1;
        } else {
            if (z12) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = 2;
        }
        application.getPackageManager().setComponentEnabledSetting(new ComponentName(application, (Class<?>) IntentDispatcherActivity.class), i11, 1);
        if (C17759a.m57808F0() && Build.VERSION.SDK_INT < 31) {
            z11 = true;
        }
        if (z11) {
            i12 = 1;
        } else {
            if (z11) {
                throw new NoWhenBranchMatchedException();
            }
            i12 = 2;
        }
        application.getPackageManager().setComponentEnabledSetting(new ComponentName(application, IntentDispatcherActivity.class.getName() + "Compat"), i12, 1);
        application.getPackageManager().setComponentEnabledSetting(new ComponentName(application, (Class<?>) DispatcherActivity.class), C17759a.m57808F0() ? 2 : 1, 1);
    }
}
