package com.aliexpress.aer.tokenInfo.memory;

import androidx.paging.AbstractC2394o;
import com.aliexpress.aer.tokenInfo.AerTokenData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.tokenInfo.memory.a */
/* loaded from: classes.dex */
public final class C7475a {

    /* renamed from: a */
    public final AerTokenData f23237a;

    /* renamed from: b */
    public final boolean f23238b;

    public C7475a(AerTokenData data, boolean z11) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f23237a = data;
        this.f23238b = z11;
    }

    /* renamed from: a */
    public final AerTokenData m28438a() {
        return this.f23237a;
    }

    /* renamed from: b */
    public final boolean m28439b() {
        return this.f23238b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7475a)) {
            return false;
        }
        C7475a c7475a = (C7475a) obj;
        return Intrinsics.areEqual(this.f23237a, c7475a.f23237a) && this.f23238b == c7475a.f23238b;
    }

    public int hashCode() {
        return (this.f23237a.hashCode() * 31) + AbstractC2394o.m11299a(this.f23238b);
    }

    public String toString() {
        return "AerTokens(data=" + this.f23237a + ", isConfirmed=" + this.f23238b + ")";
    }
}
