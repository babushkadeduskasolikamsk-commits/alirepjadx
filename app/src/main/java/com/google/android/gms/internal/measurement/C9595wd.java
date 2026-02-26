package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.wd */
/* loaded from: classes.dex */
public final class C9595wd implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9595wd f29372b = new C9595wd();

    /* renamed from: a */
    public final InterfaceC11271s f29373a = Suppliers.m40551b(new C9643zd());

    /* renamed from: a */
    public static boolean m36132a() {
        return f29372b.get().zza();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9627yd get() {
        return (InterfaceC9627yd) this.f29373a.get();
    }
}
