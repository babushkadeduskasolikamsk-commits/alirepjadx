package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.pe */
/* loaded from: classes.dex */
public final class C9479pe implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9479pe f29264b = new C9479pe();

    /* renamed from: a */
    public final InterfaceC11271s f29265a = Suppliers.m40551b(new C9513re());

    /* renamed from: a */
    public static boolean m35412a() {
        return f29264b.get().zza();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9496qe get() {
        return (InterfaceC9496qe) this.f29265a.get();
    }
}
