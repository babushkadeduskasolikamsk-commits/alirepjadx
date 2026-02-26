package com.aliexpress.aer.webview.presentation.webview;

import com.aliexpress.aer.webview.data.pojo.Event;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/webview/data/pojo/Event;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/webview/data/pojo/Event;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$postMessage$1$parsedEvent$1", m58029f = "AndroidJavaScriptBridge.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AndroidJavaScriptBridge$postMessage$1$parsedEvent$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Event>, Object> {
    final /* synthetic */ String $event;
    int label;
    final /* synthetic */ AndroidJavaScriptBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidJavaScriptBridge$postMessage$1$parsedEvent$1(AndroidJavaScriptBridge androidJavaScriptBridge, String str, Continuation<? super AndroidJavaScriptBridge$postMessage$1$parsedEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = androidJavaScriptBridge;
        this.$event = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidJavaScriptBridge$postMessage$1$parsedEvent$1(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.f23621h.m44585n(this.$event, Event.class);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Event> continuation) {
        return ((AndroidJavaScriptBridge$postMessage$1$parsedEvent$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
