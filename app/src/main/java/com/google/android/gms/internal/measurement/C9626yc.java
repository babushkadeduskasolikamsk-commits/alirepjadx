package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.yc */
/* loaded from: classes.dex */
public final class C9626yc implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9626yc f29475b = new C9626yc();

    /* renamed from: a */
    public final InterfaceC11271s f29476a = Suppliers.m40551b(new C9224ad());

    /* renamed from: a */
    public static long m36226a() {
        return f29475b.get().zza();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9642zc get() {
        return (InterfaceC9642zc) this.f29476a.get();
    }
}
