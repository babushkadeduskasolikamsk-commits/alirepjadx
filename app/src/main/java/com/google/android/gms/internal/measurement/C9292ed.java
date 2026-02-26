package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.ed */
/* loaded from: classes.dex */
public final class C9292ed implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9292ed f29028b = new C9292ed();

    /* renamed from: a */
    public final InterfaceC11271s f29029a = Suppliers.m40551b(new C9326gd());

    /* renamed from: a */
    public static boolean m34910a() {
        return f29028b.get().zza();
    }

    /* renamed from: b */
    public static boolean m34911b() {
        return f29028b.get().zzb();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9309fd get() {
        return (InterfaceC9309fd) this.f29029a.get();
    }
}
