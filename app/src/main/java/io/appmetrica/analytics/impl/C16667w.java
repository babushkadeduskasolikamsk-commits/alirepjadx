package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.impl.w */
/* loaded from: classes6.dex */
public final class C16667w extends Lambda implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ C16617u f48797a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16667w(C16617u c16617u) {
        super(1);
        this.f48797a = c16617u;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f48797a.f48673h = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
