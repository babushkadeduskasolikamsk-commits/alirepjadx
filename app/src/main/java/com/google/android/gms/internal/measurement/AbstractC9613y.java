package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.y */
/* loaded from: classes5.dex */
public abstract class AbstractC9613y {

    /* renamed from: a */
    public final List f29458a = new ArrayList();

    /* renamed from: a */
    public abstract InterfaceC9498r mo34703a(String str, C9486q4 c9486q4, List list);

    /* renamed from: b */
    public final InterfaceC9498r m36169b(String str) {
        if (this.f29458a.contains(AbstractC9504r5.m35515e(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
