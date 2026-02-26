package com.aliexpress.aer.reviews.delivery.presentation.viewmodel;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.reviews.delivery.data.repository.DeliveryConfigRepositoryImpl;
import com.aliexpress.aer.reviews.delivery.data.repository.DeliveryCreateRepositoryImpl;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;

/* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.d */
/* loaded from: classes4.dex */
public final class C7193d implements C2169q0.b {
    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(DeliveryReviewCreateViewModel.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        ClientCompat clientCompatM19235a = AbstractC4595a.m19235a(C4603d.f16735t.m19289l());
        return new DeliveryReviewCreateViewModel(new DeliveryConfigRepositoryImpl(clientCompatM19235a), new DeliveryCreateRepositoryImpl(clientCompatM19235a));
    }
}
