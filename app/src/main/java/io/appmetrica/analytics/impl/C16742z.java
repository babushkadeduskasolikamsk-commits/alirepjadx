package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.impl.z */
/* loaded from: classes6.dex */
public final class C16742z extends Lambda implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ C16617u f48916a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16742z(C16617u c16617u) {
        super(1);
        this.f48916a = c16617u;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f48916a.f48672g = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
