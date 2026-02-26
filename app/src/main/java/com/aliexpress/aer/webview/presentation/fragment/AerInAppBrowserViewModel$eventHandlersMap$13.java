package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p194eo.C14283h;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$13 extends FunctionReferenceImpl implements Function2<C14283h, Continuation<? super Unit>, Object>, SuspendFunction {
    public AerInAppBrowserViewModel$eventHandlersMap$13(Object obj) {
        super(2, obj, AerInAppBrowserViewModel.class, "onShareEventHandler", "onShareEventHandler(Lcom/aliexpress/aer/webview/domain/entity/Share;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C14283h c14283h, Continuation<? super Unit> continuation) {
        return ((AerInAppBrowserViewModel) this.receiver).m28864v1(c14283h, continuation);
    }
}
