package com.fusion;

import kotlin.jvm.internal.Intrinsics;
import p830zx.AbstractC23453a;

/* renamed from: com.fusion.l */
/* loaded from: classes.dex */
public final class C8790l extends AbstractC23453a implements Comparable {

    /* renamed from: e */
    public final String f27200e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8790l(String string) {
        super(string);
        Intrinsics.checkNotNullParameter(string, "string");
        this.f27200e = string;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(C8790l other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return super.m74209a(other);
    }

    /* renamed from: e */
    public final int m33009e(String other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return super.m74209a(new C8790l(other));
    }

    @Override // p830zx.AbstractC23453a
    public boolean equals(Object obj) {
        return (obj instanceof C8790l) && Intrinsics.areEqual(((C8790l) obj).f27200e, this.f27200e);
    }

    @Override // p830zx.AbstractC23453a
    public int hashCode() {
        return (super.hashCode() * 31) + this.f27200e.hashCode();
    }
}
