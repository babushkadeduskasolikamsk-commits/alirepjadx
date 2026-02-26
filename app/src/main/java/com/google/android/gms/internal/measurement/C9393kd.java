package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.kd */
/* loaded from: classes.dex */
public final class C9393kd implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9393kd f29147b = new C9393kd();

    /* renamed from: a */
    public final InterfaceC11271s f29148a = Suppliers.m40551b(new C9427md());

    /* renamed from: a */
    public static boolean m35123a() {
        f29147b.get().zza();
        return true;
    }

    /* renamed from: b */
    public static boolean m35124b() {
        return f29147b.get().zzb();
    }

    /* renamed from: c */
    public static boolean m35125c() {
        return f29147b.get().mo35150c();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9410ld get() {
        return (InterfaceC9410ld) this.f29148a.get();
    }
}
