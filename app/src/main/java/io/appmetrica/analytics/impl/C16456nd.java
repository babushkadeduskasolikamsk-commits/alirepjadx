package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* renamed from: io.appmetrica.analytics.impl.nd */
/* loaded from: classes6.dex */
public final /* synthetic */ class C16456nd extends FunctionReferenceImpl implements Function1 {
    public C16456nd(C16481od c16481od) {
        super(1, c16481od, C16481od.class, "markCrashCompletedAndDeleteCompletedCrashes", "markCrashCompletedAndDeleteCompletedCrashes(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C16481od c16481od = (C16481od) this.receiver;
        c16481od.f48298a.markCrashCompleted((String) obj);
        c16481od.f48298a.deleteCompletedCrashes();
        return Unit.INSTANCE;
    }
}
