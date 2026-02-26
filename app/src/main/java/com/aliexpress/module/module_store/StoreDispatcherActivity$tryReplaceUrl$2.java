package com.aliexpress.module.module_store;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/String;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.module.module_store.StoreDispatcherActivity$tryReplaceUrl$2", m58029f = "StoreDispatcherActivity.kt", m58030i = {}, m58031l = {86}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class StoreDispatcherActivity$tryReplaceUrl$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super String>, Object> {
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ StoreDispatcherActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreDispatcherActivity$tryReplaceUrl$2(StoreDispatcherActivity storeDispatcherActivity, String str, Continuation<? super StoreDispatcherActivity$tryReplaceUrl$2> continuation) {
        super(2, continuation);
        this.this$0 = storeDispatcherActivity;
        this.$url = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreDispatcherActivity$tryReplaceUrl$2(this.this$0, this.$url, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                StoreDispatcherActivity$tryReplaceUrl$2$result$1 storeDispatcherActivity$tryReplaceUrl$2$result$1 = new StoreDispatcherActivity$tryReplaceUrl$2$result$1(this.this$0, this.$url, null);
                this.label = 1;
                obj = TimeoutKt.m58308c(1000L, storeDispatcherActivity$tryReplaceUrl$2$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (String) obj;
        } catch (TimeoutCancellationException unused) {
            return null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super String> continuation) {
        return ((StoreDispatcherActivity$tryReplaceUrl$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
