package com.aliexpress.aer.webview.presentation.fragment;

import com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$9 extends FunctionReferenceImpl implements Function1<AerWebViewParameters.C7533c, Unit> {
    public AerInAppBrowserViewModel$eventHandlersMap$9(Object obj) {
        super(1, obj, AerInAppBrowserViewModel.class, "onNewToolbarConfigEventHandler", "onNewToolbarConfigEventHandler(Lcom/aliexpress/aer/webview/domain/usecase/AerWebViewParameters$ToolbarConfig;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AerWebViewParameters.C7533c c7533c) {
        invoke2(c7533c);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AerWebViewParameters.C7533c p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((AerInAppBrowserViewModel) this.receiver).m28855n1(p02);
    }
}
