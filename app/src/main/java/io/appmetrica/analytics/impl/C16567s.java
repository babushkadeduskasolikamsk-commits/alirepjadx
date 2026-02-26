package io.appmetrica.analytics.impl;

import android.app.Activity;
import java.util.WeakHashMap;

/* renamed from: io.appmetrica.analytics.impl.s */
/* loaded from: classes6.dex */
public final class C16567s {

    /* renamed from: a */
    public final WeakHashMap f48518a = new WeakHashMap();

    /* renamed from: a */
    public final boolean m55368a(Activity activity, EnumC16542r enumC16542r) {
        if (activity != null && this.f48518a.get(activity) == enumC16542r) {
            return false;
        }
        if (activity == null) {
            return true;
        }
        this.f48518a.put(activity, enumC16542r);
        return true;
    }
}
