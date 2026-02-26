package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public AerInAppBrowserViewModel$eventHandlersMap$1(Object obj) {
        super(1, obj, AerInAppBrowserViewModel.class, "onCallPhoneEventHandler", "onCallPhoneEventHandler(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((AerInAppBrowserViewModel) this.receiver).m28847f1(p02);
    }
}
