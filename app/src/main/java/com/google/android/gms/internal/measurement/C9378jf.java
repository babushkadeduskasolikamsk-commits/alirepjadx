package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.jf */
/* loaded from: classes.dex */
public final class C9378jf implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9378jf f29134b = new C9378jf();

    /* renamed from: a */
    public final InterfaceC11271s f29135a = Suppliers.m40551b(new C9412lf());

    /* renamed from: a */
    public static boolean m35071a() {
        return f29134b.get().zza();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9395kf get() {
        return (InterfaceC9395kf) this.f29135a.get();
    }
}
