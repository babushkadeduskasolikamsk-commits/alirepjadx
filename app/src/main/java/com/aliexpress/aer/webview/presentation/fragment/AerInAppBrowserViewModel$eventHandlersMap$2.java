package com.aliexpress.aer.webview.presentation.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class AerInAppBrowserViewModel$eventHandlersMap$2 extends AdaptedFunctionReference implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
    public AerInAppBrowserViewModel$eventHandlersMap$2(Object obj) {
        super(1, obj, AerInAppBrowserViewModel.class, "onCaptchaVerifySuccessEventHandler", "onCaptchaVerifySuccessEventHandler-PtdJZtk()Ljava/lang/Object;", 12);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return AerInAppBrowserViewModel.m28817z0((AerInAppBrowserViewModel) this.receiver, continuation);
    }
}
