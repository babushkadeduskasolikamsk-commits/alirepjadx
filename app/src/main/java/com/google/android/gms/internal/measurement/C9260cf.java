package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.cf */
/* loaded from: classes.dex */
public final class C9260cf implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9260cf f28973b = new C9260cf();

    /* renamed from: a */
    public final InterfaceC11271s f28974a = Suppliers.m40551b(new C9294ef());

    /* renamed from: a */
    public static boolean m34833a() {
        return f28973b.get().zza();
    }

    /* renamed from: b */
    public static boolean m34834b() {
        return f28973b.get().zzb();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9277df get() {
        return (InterfaceC9277df) this.f28974a.get();
    }
}
