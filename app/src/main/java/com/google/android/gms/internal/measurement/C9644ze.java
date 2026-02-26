package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.ze */
/* loaded from: classes.dex */
public final class C9644ze implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9644ze f29492b = new C9644ze();

    /* renamed from: a */
    public final InterfaceC11271s f29493a = Suppliers.m40551b(new C9243bf());

    /* renamed from: a */
    public static boolean m36249a() {
        return f29492b.get().zza();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9226af get() {
        return (InterfaceC9226af) this.f29493a.get();
    }
}
