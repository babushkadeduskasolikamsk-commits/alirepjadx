package androidx.work;

import android.content.Context;
import androidx.work.impl.C2949e0;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class WorkManager {

    /* loaded from: classes3.dex */
    public enum UpdateResult {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    /* renamed from: g */
    public static WorkManager m13715g() {
        C2949e0 c2949e0M13892o = C2949e0.m13892o();
        if (c2949e0M13892o != null) {
            return c2949e0M13892o;
        }
        throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
    }

    /* renamed from: h */
    public static WorkManager m13716h(Context context) {
        return C2949e0.m13893p(context);
    }

    /* renamed from: i */
    public static void m13717i(Context context, C2922a c2922a) {
        C2949e0.m13891i(context, c2922a);
    }

    /* renamed from: a */
    public abstract InterfaceC2997o mo13718a(String str);

    /* renamed from: b */
    public final InterfaceC2997o m13719b(AbstractC3003u abstractC3003u) {
        return mo13720c(Collections.singletonList(abstractC3003u));
    }

    /* renamed from: c */
    public abstract InterfaceC2997o mo13720c(List list);

    /* renamed from: d */
    public abstract InterfaceC2997o mo13721d(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, C2998p c2998p);

    /* renamed from: e */
    public InterfaceC2997o m13722e(String str, ExistingWorkPolicy existingWorkPolicy, C2996n c2996n) {
        return mo13723f(str, existingWorkPolicy, Collections.singletonList(c2996n));
    }

    /* renamed from: f */
    public abstract InterfaceC2997o mo13723f(String str, ExistingWorkPolicy existingWorkPolicy, List list);
}
