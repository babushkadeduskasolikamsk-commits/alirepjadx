package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.rc */
/* loaded from: classes.dex */
public final class C9511rc implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9511rc f29309b = new C9511rc();

    /* renamed from: a */
    public final InterfaceC11271s f29310a = Suppliers.m40551b(new C9545tc());

    /* renamed from: a */
    public static boolean m35535a() {
        return f29309b.get().zza();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9528sc get() {
        return (InterfaceC9528sc) this.f29310a.get();
    }
}
