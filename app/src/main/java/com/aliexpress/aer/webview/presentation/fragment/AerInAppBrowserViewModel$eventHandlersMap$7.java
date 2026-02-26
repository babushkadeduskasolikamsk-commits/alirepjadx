package com.aliexpress.aer.webview.presentation.fragment;

import com.aliexpress.aer.webview.data.pojo.LocationResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$7 extends FunctionReferenceImpl implements Function1<Continuation<? super LocationResult>, Object>, SuspendFunction {
    public AerInAppBrowserViewModel$eventHandlersMap$7(Object obj) {
        super(1, obj, AerInAppBrowserViewModel.class, "onGeolocationEventHandler", "onGeolocationEventHandler(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super LocationResult> continuation) {
        return ((AerInAppBrowserViewModel) this.receiver).m28852k1(continuation);
    }
}
