package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.ve */
/* loaded from: classes.dex */
public final class C9580ve implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9580ve f29362b = new C9580ve();

    /* renamed from: a */
    public final InterfaceC11271s f29363a = Suppliers.m40551b(new C9612xe());

    /* renamed from: a */
    public static boolean m35920a() {
        return f29362b.get().zza();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9596we get() {
        return (InterfaceC9596we) this.f29363a.get();
    }
}
