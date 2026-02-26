package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.ff */
/* loaded from: classes.dex */
public final class C9311ff implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9311ff f29050b = new C9311ff();

    /* renamed from: a */
    public final InterfaceC11271s f29051a = Suppliers.m40551b(new C9345hf());

    /* renamed from: a */
    public static boolean m34943a() {
        f29050b.get().zza();
        return true;
    }

    /* renamed from: b */
    public static boolean m34944b() {
        return f29050b.get().zzb();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9328gf get() {
        return (InterfaceC9328gf) this.f29051a.get();
    }
}
