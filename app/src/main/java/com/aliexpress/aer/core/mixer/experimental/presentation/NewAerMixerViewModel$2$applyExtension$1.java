package com.aliexpress.aer.core.mixer.experimental.presentation;

import com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class NewAerMixerViewModel$2$applyExtension$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public NewAerMixerViewModel$2$applyExtension$1(Object obj) {
        super(0, obj, FusionNetworkServiceImpl.class, "cancel", "cancel()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((FusionNetworkServiceImpl) this.receiver).m20810m();
    }
}
