package com.aliexpress.aer.core.network.shared.interceptors.fresh.abid;

import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.Result;
import com.aliexpress.aer.core.network.shared.interceptors.common.MixerAbIdUtils;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.AbIdInterceptor;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p461oh.C19668d;
import p815zg.InterfaceC23407a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.network.shared.interceptors.fresh.abid.AbIdInterceptor$requestAbId$1", m58029f = "AbIdInterceptor.kt", m58030i = {}, m58031l = {45}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AbIdInterceptor$requestAbId$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AbIdInterceptor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbIdInterceptor$requestAbId$1(AbIdInterceptor abIdInterceptor, Continuation<? super AbIdInterceptor$requestAbId$1> continuation) {
        super(2, continuation);
        this.this$0 = abIdInterceptor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbIdInterceptor$requestAbId$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws AbIdInterceptor.AbIdRequestNoHeaderException {
        String strM21272g;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC23407a interfaceC23407aM62792c = C19668d.f57656a.m62792c();
            C5216b c5216b = new C5216b();
            this.label = 1;
            obj = interfaceC23407aM62792c.mo15941b(c5216b, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Response response = (Response) obj;
        Result result = response.getResult();
        if (result instanceof Result.Success) {
            strM21272g = this.this$0.m21272g(response.getRaw().getHeaders(), "x-aer-abid");
            if (strM21272g == null) {
                this.this$0.m21278m(response);
                throw new KotlinNothingValueException();
            }
        } else {
            if (!(result instanceof Result.Error)) {
                if (!(result instanceof Result.Other)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.this$0.m21276k(response);
                throw new KotlinNothingValueException();
            }
            strM21272g = this.this$0.m21272g(response.getRaw().getHeaders(), "x-aer-abid");
            if (strM21272g == null) {
                this.this$0.m21277l(response);
                throw new KotlinNothingValueException();
            }
        }
        this.this$0.m21273h().mo64655a(strM21272g);
        MixerAbIdUtils.f18055a.m21204h(strM21272g);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AbIdInterceptor$requestAbId$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
