package com.fusion.nodes.standard;

import com.fusion.functions.C8682a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.standard.h */
/* loaded from: classes4.dex */
public final class C8845h {

    /* renamed from: a */
    public final C8682a f27515a;

    /* renamed from: b */
    public final int f27516b;

    public C8845h(C8682a arrayAddition, int i11) {
        Intrinsics.checkNotNullParameter(arrayAddition, "arrayAddition");
        this.f27515a = arrayAddition;
        this.f27516b = i11;
    }

    /* renamed from: a */
    public final C8682a m33323a() {
        return this.f27515a;
    }

    /* renamed from: b */
    public final int m33324b() {
        return this.f27516b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8845h)) {
            return false;
        }
        C8845h c8845h = (C8845h) obj;
        return Intrinsics.areEqual(this.f27515a, c8845h.f27515a) && this.f27516b == c8845h.f27516b;
    }

    public int hashCode() {
        return (this.f27515a.hashCode() * 31) + this.f27516b;
    }

    public String toString() {
        return "LazyListAddition(arrayAddition=" + this.f27515a + ", partGlobalFactoryId=" + this.f27516b + ")";
    }
}
