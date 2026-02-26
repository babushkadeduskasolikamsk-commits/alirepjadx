package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.qd */
/* loaded from: classes.dex */
public final class C9495qd implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9495qd f29280b = new C9495qd();

    /* renamed from: a */
    public final InterfaceC11271s f29281a = Suppliers.m40551b(new C9529sd());

    /* renamed from: a */
    public static boolean m35470a() {
        return f29280b.get().zza();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9512rd get() {
        return (InterfaceC9512rd) this.f29281a.get();
    }
}
