package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.impl.Uc */
/* loaded from: classes6.dex */
public final class C15985Uc extends Lambda implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ C16031Wa f46930a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15985Uc(C16031Wa c16031Wa) {
        super(1);
        this.f46930a = c16031Wa;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C15647Gc c15647Gc = (C15647Gc) ((Map.Entry) obj).getValue();
        return c15647Gc.f46154b.parse(this.f46930a);
    }
}
