package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p194eo.C14284i;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$14 extends FunctionReferenceImpl implements Function2<C14284i, Continuation<? super Boolean>, Object>, SuspendFunction {
    public AerInAppBrowserViewModel$eventHandlersMap$14(Object obj) {
        super(2, obj, AerInAppBrowserViewModel.class, "onShareFileEventHandler", "onShareFileEventHandler(Lcom/aliexpress/aer/webview/domain/entity/ShareFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C14284i c14284i, Continuation<? super Boolean> continuation) {
        return ((AerInAppBrowserViewModel) this.receiver).m28866w1(c14284i, continuation);
    }
}
