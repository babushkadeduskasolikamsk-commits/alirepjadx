package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$10 extends FunctionReferenceImpl implements Function4<String, String, String, Continuation<? super Unit>, Object>, SuspendFunction {
    public AerInAppBrowserViewModel$eventHandlersMap$10(Object obj) {
        super(4, obj, AerInAppBrowserViewModel.class, "onSaveBlobEventHandler", "onSaveBlobEventHandler(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(String str, String str2, String str3, Continuation<? super Unit> continuation) {
        return ((AerInAppBrowserViewModel) this.receiver).m28859r1(str, str2, str3, continuation);
    }
}
