package com.aliexpress.aer.core.utils.restart;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.core.utils.restart.a */
/* loaded from: classes.dex */
public final class C5299a {

    /* renamed from: a */
    public static final C5299a f18353a = new C5299a();

    /* renamed from: b */
    public static Boolean f18354b;

    /* renamed from: a */
    public final boolean m21573a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = f18354b;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zM21574b = m21574b(context);
        f18354b = Boolean.valueOf(zM21574b);
        return zM21574b;
    }

    /* renamed from: b */
    public final boolean m21574b(Context context) {
        int iMyPid = Process.myPid();
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    String processName = runningAppProcessInfo.processName;
                    Intrinsics.checkNotNullExpressionValue(processName, "processName");
                    if (StringsKt.endsWith$default(processName, ":restart", false, 2, (Object) null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public final void m21575c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RestartAppActivity.INSTANCE.m21572b(context);
    }
}
