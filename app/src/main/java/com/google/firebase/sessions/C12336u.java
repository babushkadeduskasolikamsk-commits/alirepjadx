package com.google.firebase.sessions;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n00.AbstractC19282p;

/* renamed from: com.google.firebase.sessions.u */
/* loaded from: classes5.dex */
public final class C12336u {

    /* renamed from: a */
    public static final C12336u f37093a = new C12336u();

    /* renamed from: b */
    public static /* synthetic */ C12335t m44549b(C12336u c12336u, String str, int i11, int i12, boolean z11, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        if ((i13 & 8) != 0) {
            z11 = false;
        }
        return c12336u.m44550a(str, i11, i12, z11);
    }

    /* renamed from: a */
    public final C12335t m44550a(String str, int i11, int i12, boolean z11) {
        return new C12335t(str, i11, i12, z11);
    }

    /* renamed from: c */
    public final List m44551c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i11 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = CollectionsKt.emptyList();
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i11) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            String str2 = runningAppProcessInfo.processName;
            Intrinsics.checkNotNullExpressionValue(str2, "runningAppProcessInfo.processName");
            arrayList2.add(new C12335t(str2, runningAppProcessInfo.pid, runningAppProcessInfo.importance, Intrinsics.areEqual(runningAppProcessInfo.processName, str)));
        }
        return arrayList2;
    }

    /* renamed from: d */
    public final C12335t m44552d(Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = m44551c(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((C12335t) next).m44546b() == iMyPid) {
                break;
            }
        }
        C12335t c12335t = (C12335t) next;
        return c12335t == null ? m44549b(this, m44553e(), iMyPid, 0, false, 12, null) : c12335t;
    }

    /* renamed from: e */
    public final String m44553e() throws Throwable {
        String processName;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 > 33) {
            String strMyProcessName = Process.myProcessName();
            Intrinsics.checkNotNullExpressionValue(strMyProcessName, "myProcessName()");
            return strMyProcessName;
        }
        if (i11 >= 28 && (processName = Application.getProcessName()) != null) {
            return processName;
        }
        String strM61942a = AbstractC19282p.m61942a();
        return strM61942a != null ? strM61942a : "";
    }
}
