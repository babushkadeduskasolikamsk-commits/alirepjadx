package com.aliexpress.aer.core.cookie.usecase;

import com.aliexpress.aer.core.cookie.C4852b;
import java.util.Iterator;
import java.util.Set;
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

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase$executeInternal$2", m58029f = "ClearUserCookiesUseCase.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nClearUserCookiesUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClearUserCookiesUseCase.kt\ncom/aliexpress/aer/core/cookie/usecase/ClearUserCookiesUseCase$executeInternal$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1869#2:62\n1869#2,2:63\n1870#2:65\n*S KotlinDebug\n*F\n+ 1 ClearUserCookiesUseCase.kt\ncom/aliexpress/aer/core/cookie/usecase/ClearUserCookiesUseCase$executeInternal$2\n*L\n35#1:62\n36#1:63,2\n35#1:65\n*E\n"})
/* loaded from: classes4.dex */
public final class ClearUserCookiesUseCase$executeInternal$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<String> $domains;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ClearUserCookiesUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearUserCookiesUseCase$executeInternal$2(Set<String> set, ClearUserCookiesUseCase clearUserCookiesUseCase, Continuation<? super ClearUserCookiesUseCase$executeInternal$2> continuation) {
        super(2, continuation);
        this.$domains = set;
        this.this$0 = clearUserCookiesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ClearUserCookiesUseCase$executeInternal$2 clearUserCookiesUseCase$executeInternal$2 = new ClearUserCookiesUseCase$executeInternal$2(this.$domains, this.this$0, continuation);
        clearUserCookiesUseCase$executeInternal$2.L$0 = obj;
        return clearUserCookiesUseCase$executeInternal$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
        Set<String> set = this.$domains;
        ClearUserCookiesUseCase clearUserCookiesUseCase = this.this$0;
        for (String str : set) {
            Iterator it = C4852b.f17344a.m20243a().iterator();
            while (it.hasNext()) {
                clearUserCookiesUseCase.m20269f(interfaceC18448n0, str, ((String) it.next()) + "=;expires=Sat, 1 Jan 2000 00:00:01 UTC;");
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ClearUserCookiesUseCase$executeInternal$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
