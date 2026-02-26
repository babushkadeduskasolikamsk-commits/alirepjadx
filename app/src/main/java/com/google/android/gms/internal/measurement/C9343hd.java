package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.hd */
/* loaded from: classes.dex */
public final class C9343hd implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9343hd f29094b = new C9343hd();

    /* renamed from: a */
    public final InterfaceC11271s f29095a = Suppliers.m40551b(new C9376jd());

    /* renamed from: a */
    public static boolean m35013a() {
        f29094b.get().zza();
        return true;
    }

    /* renamed from: b */
    public static boolean m35014b() {
        return f29094b.get().zzb();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9360id get() {
        return (InterfaceC9360id) this.f29095a.get();
    }
}
