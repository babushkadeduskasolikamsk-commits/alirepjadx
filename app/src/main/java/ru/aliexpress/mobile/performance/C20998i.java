package ru.aliexpress.mobile.performance;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ru.aliexpress.mobile.performance.i */
/* loaded from: classes3.dex */
public final class C20998i {

    /* renamed from: a */
    public final String f62316a;

    /* renamed from: b */
    public final String f62317b;

    /* renamed from: c */
    public double f62318c;

    /* renamed from: d */
    public final long[] f62319d;

    public C20998i(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f62316a = name;
        this.f62317b = str;
        this.f62319d = new long[C21001j0.f62324a.m67313b()];
    }

    /* renamed from: a */
    public final double m67306a() {
        return this.f62318c;
    }

    /* renamed from: b */
    public final void m67307b(double d11, int i11) {
        int iM67312a = C21001j0.f62324a.m67312a(d11);
        this.f62318c += d11 * i11;
        long[] jArr = this.f62319d;
        jArr[iM67312a] = jArr[iM67312a] + i11;
    }

    /* renamed from: c */
    public final Map m67308c() {
        HashMap map = new HashMap();
        int length = this.f62319d.length;
        for (int i11 = 0; i11 < length; i11++) {
            long j11 = this.f62319d[i11];
            if (j11 > 0) {
                map.put(C21001j0.f62324a.m67314c(i11), Long.valueOf(j11));
            }
        }
        return map;
    }
}
