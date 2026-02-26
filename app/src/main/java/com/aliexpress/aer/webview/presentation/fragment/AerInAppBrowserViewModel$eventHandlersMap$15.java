package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p194eo.InterfaceC14278c;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$15 extends FunctionReferenceImpl implements Function1<Continuation<? super InterfaceC14278c>, Object>, SuspendFunction {
    public AerInAppBrowserViewModel$eventHandlersMap$15(Object obj) {
        super(1, obj, AerInAppBrowserViewModel.class, "onGetContactsEventHandler", "onGetContactsEventHandler(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super InterfaceC14278c> continuation) {
        return ((AerInAppBrowserViewModel) this.receiver).m28853l1(continuation);
    }
}
