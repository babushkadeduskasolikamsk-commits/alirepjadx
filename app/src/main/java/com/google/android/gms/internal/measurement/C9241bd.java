package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.bd */
/* loaded from: classes.dex */
public final class C9241bd implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9241bd f28952b = new C9241bd();

    /* renamed from: a */
    public final InterfaceC11271s f28953a = Suppliers.m40551b(new C9275dd());

    /* renamed from: a */
    public static boolean m34789a() {
        return f28952b.get().zza();
    }

    /* renamed from: b */
    public static boolean m34790b() {
        return f28952b.get().zzb();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9258cd get() {
        return (InterfaceC9258cd) this.f28953a.get();
    }
}
