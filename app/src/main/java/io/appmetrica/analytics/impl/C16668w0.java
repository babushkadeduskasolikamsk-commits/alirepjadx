package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.w0 */
/* loaded from: classes6.dex */
public final class C16668w0 {

    /* renamed from: a */
    public final NativeCrashSource f48798a;

    /* renamed from: b */
    public final String f48799b;

    /* renamed from: c */
    public final String f48800c;

    /* renamed from: d */
    public final String f48801d;

    /* renamed from: e */
    public final long f48802e;

    /* renamed from: f */
    public final C16693x0 f48803f;

    public C16668w0(NativeCrashSource nativeCrashSource, String str, String str2, String str3, long j11, C16693x0 c16693x0) {
        this.f48798a = nativeCrashSource;
        this.f48799b = str;
        this.f48800c = str2;
        this.f48801d = str3;
        this.f48802e = j11;
        this.f48803f = c16693x0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16668w0)) {
            return false;
        }
        C16668w0 c16668w0 = (C16668w0) obj;
        return this.f48798a == c16668w0.f48798a && Intrinsics.areEqual(this.f48799b, c16668w0.f48799b) && Intrinsics.areEqual(this.f48800c, c16668w0.f48800c) && Intrinsics.areEqual(this.f48801d, c16668w0.f48801d) && this.f48802e == c16668w0.f48802e && Intrinsics.areEqual(this.f48803f, c16668w0.f48803f);
    }

    public final int hashCode() {
        int iHashCode = (this.f48801d.hashCode() + ((this.f48800c.hashCode() + ((this.f48799b.hashCode() + (this.f48798a.hashCode() * 31)) * 31)) * 31)) * 31;
        long j11 = this.f48802e;
        return this.f48803f.hashCode() + ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31);
    }

    public final String toString() {
        return "AppMetricaNativeCrash(source=" + this.f48798a + ", handlerVersion=" + this.f48799b + ", uuid=" + this.f48800c + ", dumpFile=" + this.f48801d + ", creationTime=" + this.f48802e + ", metadata=" + this.f48803f + ')';
    }
}
