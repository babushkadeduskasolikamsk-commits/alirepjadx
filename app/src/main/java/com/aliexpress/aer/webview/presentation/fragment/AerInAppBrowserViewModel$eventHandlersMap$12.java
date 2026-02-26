package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$12 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public AerInAppBrowserViewModel$eventHandlersMap$12(Object obj) {
        super(1, obj, AerInAppBrowserViewModel.class, "onSetProgressVisibilityEventHandler", "onSetProgressVisibilityEventHandler(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z11) {
        ((AerInAppBrowserViewModel) this.receiver).m28862u1(z11);
    }
}
