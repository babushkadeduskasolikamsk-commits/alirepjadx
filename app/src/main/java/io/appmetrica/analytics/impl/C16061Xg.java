package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.Xg */
/* loaded from: classes6.dex */
public final class C16061Xg {

    /* renamed from: a */
    public final C15954T5 f47091a;

    /* renamed from: b */
    public final boolean f47092b;

    /* renamed from: c */
    public final int f47093c;

    /* renamed from: d */
    public final HashMap f47094d;

    /* renamed from: e */
    public final C16285gh f47095e;

    public C16061Xg(C15954T5 c15954t5, boolean z11, int i11, HashMap map, C16285gh c16285gh) {
        this.f47091a = c15954t5;
        this.f47092b = z11;
        this.f47093c = i11;
        this.f47094d = map;
        this.f47095e = c16285gh;
    }

    public final String toString() {
        return "ReportToSend(report=" + this.f47091a + ", serviceDataReporterType=" + this.f47093c + ", environment=" + this.f47095e + ", isCrashReport=" + this.f47092b + ", trimmedFields=" + this.f47094d + ')';
    }
}
