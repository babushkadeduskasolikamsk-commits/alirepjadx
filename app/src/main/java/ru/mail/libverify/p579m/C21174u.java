package ru.mail.libverify.p579m;

import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;
import ru.mail.platform.libverify.sms.SmsRetrieverService;

/* renamed from: ru.mail.libverify.m.u */
/* loaded from: classes6.dex */
public final class C21174u {

    /* renamed from: a */
    public final SmsRetrieverService f62930a;

    /* renamed from: b */
    public final int f62931b;

    /* renamed from: c */
    public final String f62932c;

    /* renamed from: d */
    public final long f62933d;

    public C21174u(SmsRetrieverService smsRetrieverService, int i11, String str, long j11) {
        this.f62930a = smsRetrieverService;
        this.f62931b = i11;
        this.f62932c = str;
        this.f62933d = j11;
    }

    /* renamed from: a */
    public final String m68090a() {
        return this.f62932c;
    }

    /* renamed from: b */
    public final int m68091b() {
        return this.f62931b;
    }

    /* renamed from: c */
    public final SmsRetrieverService m68092c() {
        return this.f62930a;
    }

    /* renamed from: d */
    public final long m68093d() {
        return this.f62933d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21174u)) {
            return false;
        }
        C21174u c21174u = (C21174u) obj;
        return Intrinsics.areEqual(this.f62930a, c21174u.f62930a) && this.f62931b == c21174u.f62931b && Intrinsics.areEqual(this.f62932c, c21174u.f62932c) && this.f62933d == c21174u.f62933d;
    }

    public final int hashCode() {
        return AbstractC0051k.m126a(this.f62933d) + ((this.f62932c.hashCode() + ((this.f62931b + (this.f62930a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "";
    }
}
