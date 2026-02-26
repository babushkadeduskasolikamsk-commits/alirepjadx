package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.w2 */
/* loaded from: classes6.dex */
public final class C16670w2 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16764zl fromModel(@NonNull BillingConfig billingConfig) {
        C16764zl c16764zl = new C16764zl();
        c16764zl.f48937a = billingConfig.sendFrequencySeconds;
        c16764zl.f48938b = billingConfig.firstCollectingInappMaxAgeSeconds;
        return c16764zl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        C16764zl c16764zl = (C16764zl) obj;
        return new BillingConfig(c16764zl.f48937a, c16764zl.f48938b);
    }

    @NonNull
    /* renamed from: a */
    public final BillingConfig m55531a(@NonNull C16764zl c16764zl) {
        return new BillingConfig(c16764zl.f48937a, c16764zl.f48938b);
    }
}
