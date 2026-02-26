package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.se */
/* loaded from: classes.dex */
public final class C9530se implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9530se f29319b = new C9530se();

    /* renamed from: a */
    public final InterfaceC11271s f29320a = Suppliers.m40551b(new C9564ue());

    /* renamed from: a */
    public static boolean m35584a() {
        f29319b.get().zza();
        return true;
    }

    /* renamed from: b */
    public static boolean m35585b() {
        return f29319b.get().zzb();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9547te get() {
        return (InterfaceC9547te) this.f29320a.get();
    }
}
