package io.appmetrica.analytics.impl;

import java.util.HashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.H7 */
/* loaded from: classes6.dex */
public final class C15667H7 {

    /* renamed from: a */
    public final Map f46192a;

    /* renamed from: b */
    public final String f46193b;

    /* renamed from: c */
    public final String f46194c;

    public C15667H7(String str, HashMap map, String str2) {
        this.f46193b = str;
        this.f46192a = map;
        this.f46194c = str2;
    }

    public final String toString() {
        return "DeferredDeeplinkState{mParameters=" + this.f46192a + ", mDeeplink='" + this.f46193b + "', mUnparsedReferrer='" + this.f46194c + "'}";
    }
}
