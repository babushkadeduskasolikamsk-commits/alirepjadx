package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import p194eo.C14280e;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserFragment$viewModel$2$2 extends FunctionReferenceImpl implements Function1<C14280e, Unit> {
    public AerInAppBrowserFragment$viewModel$2$2(Object obj) {
        super(1, obj, AerInAppBrowserFragment.class, "updatePageAnalyticsParams", "updatePageAnalyticsParams(Lcom/aliexpress/aer/webview/domain/entity/PageAnalyticsParams;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C14280e c14280e) {
        invoke2(c14280e);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C14280e p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((AerInAppBrowserFragment) this.receiver).m28751o7(p02);
    }
}
