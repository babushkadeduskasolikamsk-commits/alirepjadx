package io.appmetrica.analytics.coreutils.impl;

import io.appmetrica.analytics.coreutils.internal.services.FirstExecutionConditionServiceImpl;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: io.appmetrica.analytics.coreutils.impl.b */
/* loaded from: classes5.dex */
public final class C15452b extends Lambda implements Function0 {

    /* renamed from: a */
    public final /* synthetic */ UtilityServiceProvider f45719a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15452b(UtilityServiceProvider utilityServiceProvider) {
        super(0);
        this.f45719a = utilityServiceProvider;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new FirstExecutionConditionServiceImpl(this.f45719a);
    }
}
