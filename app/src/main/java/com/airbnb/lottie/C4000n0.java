package com.airbnb.lottie;

import java.util.Arrays;

/* renamed from: com.airbnb.lottie.n0 */
/* loaded from: classes3.dex */
public final class C4000n0 {

    /* renamed from: a */
    public final Object f13521a;

    /* renamed from: b */
    public final Throwable f13522b;

    public C4000n0(Object obj) {
        this.f13521a = obj;
        this.f13522b = null;
    }

    /* renamed from: a */
    public Throwable m16716a() {
        return this.f13522b;
    }

    /* renamed from: b */
    public Object m16717b() {
        return this.f13521a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4000n0)) {
            return false;
        }
        C4000n0 c4000n0 = (C4000n0) obj;
        if (m16717b() != null && m16717b().equals(c4000n0.m16717b())) {
            return true;
        }
        if (m16716a() == null || c4000n0.m16716a() == null) {
            return false;
        }
        return m16716a().toString().equals(m16716a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m16717b(), m16716a()});
    }

    public C4000n0(Throwable th2) {
        this.f13522b = th2;
        this.f13521a = null;
    }
}
