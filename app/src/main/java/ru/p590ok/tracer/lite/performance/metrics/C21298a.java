package ru.p590ok.tracer.lite.performance.metrics;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: ru.ok.tracer.lite.performance.metrics.a */
/* loaded from: classes6.dex */
public final class C21298a {

    /* renamed from: a */
    public final long f63226a;

    /* renamed from: b */
    public final String f63227b;

    /* renamed from: c */
    public final long f63228c;

    /* renamed from: d */
    public final String f63229d;

    /* renamed from: e */
    public final Map f63230e;

    public C21298a(long j11, String name, long j12, String unit, Map attributes) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.f63226a = j11;
        this.f63227b = name;
        this.f63228c = j12;
        this.f63229d = unit;
        this.f63230e = attributes;
    }

    /* renamed from: a */
    public final Map m68488a() {
        return this.f63230e;
    }

    /* renamed from: b */
    public final String m68489b() {
        return this.f63227b;
    }

    /* renamed from: c */
    public final long m68490c() {
        return this.f63226a;
    }

    /* renamed from: d */
    public final String m68491d() {
        return this.f63229d;
    }

    /* renamed from: e */
    public final long m68492e() {
        return this.f63228c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21298a)) {
            return false;
        }
        C21298a c21298a = (C21298a) obj;
        return this.f63226a == c21298a.f63226a && Intrinsics.areEqual(this.f63227b, c21298a.f63227b) && this.f63228c == c21298a.f63228c && Intrinsics.areEqual(this.f63229d, c21298a.f63229d) && Intrinsics.areEqual(this.f63230e, c21298a.f63230e);
    }

    public int hashCode() {
        return (((((((AbstractC0051k.m126a(this.f63226a) * 31) + this.f63227b.hashCode()) * 31) + AbstractC0051k.m126a(this.f63228c)) * 31) + this.f63229d.hashCode()) * 31) + this.f63230e.hashCode();
    }

    public String toString() {
        return "PerfSampleLite(timeUnixNano=" + this.f63226a + ", name=" + this.f63227b + ", value=" + this.f63228c + ", unit=" + this.f63229d + ", attributes=" + this.f63230e + ')';
    }
}
