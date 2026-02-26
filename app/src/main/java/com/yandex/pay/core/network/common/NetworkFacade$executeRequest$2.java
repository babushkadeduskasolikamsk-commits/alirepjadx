package com.yandex.pay.core.network.common;

import android.support.v4.media.AbstractC0272a;
import h70.AbstractC15054b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import okhttp3.C19687a0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/yandex/pay/core/network/common/b;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/yandex/pay/core/network/common/b;"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.core.network.common.NetworkFacade$executeRequest$2", m58029f = "NetworkFacade.kt", m58030i = {1}, m58031l = {21, 55}, m58032m = "invokeSuspend", m58033n = {"$this$checkSpecificCodes$iv"}, m58034s = {"L$0"})
@SourceDebugExtension({"SMAP\nNetworkFacade.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkFacade.kt\ncom/yandex/pay/core/network/common/NetworkFacade$executeRequest$2\n+ 2 NetworkFacade.kt\ncom/yandex/pay/core/network/common/NetworkFacade\n*L\n1#1,51:1\n29#2,7:52\n*S KotlinDebug\n*F\n+ 1 NetworkFacade.kt\ncom/yandex/pay/core/network/common/NetworkFacade$executeRequest$2\n*L\n22#1:52,7\n*E\n"})
/* loaded from: classes4.dex */
final class NetworkFacade$executeRequest$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super AbstractC13529b>, Object> {
    final /* synthetic */ NetworkName $networkName;
    final /* synthetic */ AbstractC15054b $request;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AbstractC13528a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkFacade$executeRequest$2(AbstractC13528a abstractC13528a, NetworkName networkName, AbstractC15054b abstractC15054b, Continuation<? super NetworkFacade$executeRequest$2> continuation) {
        super(2, continuation);
        this.$networkName = networkName;
        this.$request = abstractC15054b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkFacade$executeRequest$2(null, this.$networkName, this.$request, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C19687a0 c19687a0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC0272a.m854a(AbstractC13528a.m48040b(null).get(this.$networkName));
            throw new IllegalStateException(("implementation for " + this.$networkName + " must be provided!").toString());
        }
        if (i11 == 1) {
            AbstractC0272a.m854a(this.L$1);
            AbstractC0272a.m854a(this.L$0);
            ResultKt.throwOnFailure(obj);
            c19687a0 = (C19687a0) obj;
            int iM62863g = c19687a0.m62863g();
            if (iM62863g == RequestCode.FORBIDDEN.getValue() || iM62863g == RequestCode.FORBIDDEN_FRONTBACK.getValue() || iM62863g == RequestCode.UNAUTHORIZED.getValue()) {
                AbstractC13528a.m48039a(null);
                this.L$0 = c19687a0;
                this.L$1 = null;
                this.label = 2;
                throw null;
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0272a.m854a(this.L$1);
            c19687a0 = (C19687a0) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        AbstractC13528a.m48041c(null, c19687a0, this.$request.mo15060d());
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super AbstractC13529b> continuation) {
        return ((NetworkFacade$executeRequest$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
