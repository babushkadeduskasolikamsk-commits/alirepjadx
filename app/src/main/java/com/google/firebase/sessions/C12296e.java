package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;
import p780yg.AbstractC23211a;

/* renamed from: com.google.firebase.sessions.e */
/* loaded from: classes5.dex */
public final class C12296e {

    /* renamed from: a */
    public final DataCollectionState f37016a;

    /* renamed from: b */
    public final DataCollectionState f37017b;

    /* renamed from: c */
    public final double f37018c;

    public C12296e(DataCollectionState performance, DataCollectionState crashlytics, double d11) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f37016a = performance;
        this.f37017b = crashlytics;
        this.f37018c = d11;
    }

    /* renamed from: a */
    public final DataCollectionState m44445a() {
        return this.f37017b;
    }

    /* renamed from: b */
    public final DataCollectionState m44446b() {
        return this.f37016a;
    }

    /* renamed from: c */
    public final double m44447c() {
        return this.f37018c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12296e)) {
            return false;
        }
        C12296e c12296e = (C12296e) obj;
        return this.f37016a == c12296e.f37016a && this.f37017b == c12296e.f37017b && Double.compare(this.f37018c, c12296e.f37018c) == 0;
    }

    public int hashCode() {
        return (((this.f37016a.hashCode() * 31) + this.f37017b.hashCode()) * 31) + AbstractC23211a.m73543a(this.f37018c);
    }

    public String toString() {
        return "DataCollectionStatus(performance=" + this.f37016a + ", crashlytics=" + this.f37017b + ", sessionSamplingRate=" + this.f37018c + ')';
    }
}
