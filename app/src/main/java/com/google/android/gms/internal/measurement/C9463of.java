package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.of */
/* loaded from: classes5.dex */
public final class C9463of extends AbstractC9379k {

    /* renamed from: c */
    public final Callable f29234c;

    public C9463of(String str, Callable callable) {
        super("internal.appMetadata");
        this.f29234c = callable;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9379k
    /* renamed from: a */
    public final InterfaceC9498r mo34726a(C9486q4 c9486q4, List list) {
        try {
            return AbstractC9522s6.m35581a(this.f29234c.call());
        } catch (Exception unused) {
            return InterfaceC9498r.f29284U;
        }
    }
}
