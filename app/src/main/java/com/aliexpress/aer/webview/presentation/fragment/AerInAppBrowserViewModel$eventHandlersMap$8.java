package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18514w;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$8 extends FunctionReferenceImpl implements Function1<InterfaceC18514w, Unit> {
    public AerInAppBrowserViewModel$eventHandlersMap$8(Object obj) {
        super(1, obj, AerInAppBrowserViewModel.class, "onLoginEventHandler", "onLoginEventHandler(Lkotlinx/coroutines/CompletableDeferred;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC18514w interfaceC18514w) {
        invoke2(interfaceC18514w);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC18514w p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((AerInAppBrowserViewModel) this.receiver).m28854m1(p02);
    }
}
