package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$11 extends AdaptedFunctionReference implements Function1<String, Unit> {
    public AerInAppBrowserViewModel$eventHandlersMap$11(Object obj) {
        super(1, obj, AerInAppBrowserViewModel.class, "onOpenUrlEventHandler", "onOpenUrlEventHandler-JP2dKIU(Ljava/lang/String;)Ljava/lang/Object;", 8);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((AerInAppBrowserViewModel) this.receiver).m28857p1(p02);
    }
}
