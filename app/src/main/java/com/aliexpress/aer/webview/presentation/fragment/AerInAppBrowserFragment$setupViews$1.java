package com.aliexpress.aer.webview.presentation.fragment;

import com.aliexpress.aer.kernel.design.errorviews.AbstractC5593a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserFragment$setupViews$1 extends FunctionReferenceImpl implements Function1<AbstractC5593a, Unit> {
    public AerInAppBrowserFragment$setupViews$1(Object obj) {
        super(1, obj, AerInAppBrowserFragment.class, "showErrorScreenView", "showErrorScreenView(Lcom/aliexpress/aer/kernel/design/errorviews/ErrorType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC5593a abstractC5593a) {
        invoke2(abstractC5593a);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC5593a p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((AerInAppBrowserFragment) this.receiver).m28743k7(p02);
    }
}
