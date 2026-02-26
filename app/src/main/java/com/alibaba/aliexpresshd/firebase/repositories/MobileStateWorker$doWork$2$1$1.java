package com.alibaba.aliexpresshd.firebase.repositories;

import androidx.work.AbstractC2994l;
import com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.Result;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.InterfaceC18448n0;
import p502q.InterfaceC20330q;
import p511q8.C20399a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker$doWork$2$1$1", m58029f = "MobileStateWorker.kt", m58030i = {}, m58031l = {InterfaceC20330q.FROM_UC_WEBVIEW_PAGECACHE}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class MobileStateWorker$doWork$2$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC18443m $continuation;
    final /* synthetic */ FirebaseMobileData $data;
    final /* synthetic */ String $sid;
    int label;
    final /* synthetic */ MobileStateWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileStateWorker$doWork$2$1$1(MobileStateWorker mobileStateWorker, FirebaseMobileData firebaseMobileData, String str, InterfaceC18443m interfaceC18443m, Continuation<? super MobileStateWorker$doWork$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mobileStateWorker;
        this.$data = firebaseMobileData;
        this.$sid = str;
        this.$continuation = interfaceC18443m;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MobileStateWorker$doWork$2$1$1(this.this$0, this.$data, this.$sid, this.$continuation, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AbstractC2994l.a aVarM14042b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            ClientCompat clientCompatM17469l = this.this$0.m17469l();
            C20399a c20399a = new C20399a(this.$data, this.$sid);
            this.label = 1;
            obj = clientCompatM17469l.m19228g(c20399a, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Response) obj).getResult() instanceof Result.Success) {
            this.this$0.m17475r(this.$data);
            aVarM14042b = AbstractC2994l.a.m14043c();
        } else {
            aVarM14042b = AbstractC2994l.a.m14042b();
        }
        Intrinsics.checkNotNull(aVarM14042b);
        this.$continuation.mo59132p(aVarM14042b, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MobileStateWorker$doWork$2$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
