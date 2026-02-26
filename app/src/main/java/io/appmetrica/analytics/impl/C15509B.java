package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.impl.B */
/* loaded from: classes6.dex */
public final class C15509B extends Lambda implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ C16617u f45897a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15509B(C16617u c16617u) {
        super(1);
        this.f45897a = c16617u;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f45897a.f48668c = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
