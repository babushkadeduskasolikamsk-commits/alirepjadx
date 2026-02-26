package com.google.android.gms.measurement.internal;

import androidx.collection.C1401o;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.o6 */
/* loaded from: classes5.dex */
public final class C10592o6 extends C1401o {

    /* renamed from: a */
    public final /* synthetic */ C10704v6 f32009a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10592o6(C10704v6 c10704v6, int i11) {
        super(20);
        Objects.requireNonNull(c10704v6);
        this.f32009a = c10704v6;
    }

    @Override // androidx.collection.C1401o
    public final /* bridge */ /* synthetic */ Object create(Object obj) {
        String str = (String) obj;
        AbstractC13910m.m49329f(str);
        return this.f32009a.m37625o(str);
    }
}
