package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC11271s;
import com.google.common.base.Suppliers;

/* renamed from: com.google.android.gms.internal.measurement.nd */
/* loaded from: classes.dex */
public final class C9444nd implements InterfaceC11271s {

    /* renamed from: b */
    public static final C9444nd f29208b = new C9444nd();

    /* renamed from: a */
    public final InterfaceC11271s f29209a = Suppliers.m40551b(new C9478pd());

    /* renamed from: a */
    public static boolean m35263a() {
        f29208b.get().zza();
        return true;
    }

    /* renamed from: b */
    public static boolean m35264b() {
        return f29208b.get().zzb();
    }

    /* renamed from: c */
    public static boolean m35265c() {
        return f29208b.get().mo35390c();
    }

    /* renamed from: d */
    public static boolean m35266d() {
        return f29208b.get().mo35391d();
    }

    @Override // com.google.common.base.InterfaceC11271s
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9461od get() {
        return (InterfaceC9461od) this.f29209a.get();
    }
}
