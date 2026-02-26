package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$16 extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
    public AerInAppBrowserViewModel$eventHandlersMap$16(Object obj) {
        super(1, obj, AerInAppBrowserViewModel.class, "onOpenAppSettingsEventHandler", "onOpenAppSettingsEventHandler(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((AerInAppBrowserViewModel) this.receiver).m28856o1(continuation);
    }
}
