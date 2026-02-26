package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.impl.A */
/* loaded from: classes6.dex */
public final class C15484A extends Lambda implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ C16617u f45853a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15484A(C16617u c16617u) {
        super(1);
        this.f45853a = c16617u;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f45853a.f48675j = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
