package com.aliexpress.aer.core.cookie;

import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import dk.C14059a;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.sync.InterfaceC18492a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.cookie.DomainsStorageImpl$addDomains$2", m58029f = "DomainsStorageImpl.kt", m58030i = {0}, m58031l = {57}, m58032m = "invokeSuspend", m58033n = {"$this$withLock_u24default$iv"}, m58034s = {"L$0"})
@SourceDebugExtension({"SMAP\nDomainsStorageImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DomainsStorageImpl.kt\ncom/aliexpress/aer/core/cookie/DomainsStorageImpl$addDomains$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,51:1\n116#2,11:52\n*S KotlinDebug\n*F\n+ 1 DomainsStorageImpl.kt\ncom/aliexpress/aer/core/cookie/DomainsStorageImpl$addDomains$2\n*L\n33#1:52,11\n*E\n"})
/* loaded from: classes4.dex */
public final class DomainsStorageImpl$addDomains$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<String> $domains;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DomainsStorageImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DomainsStorageImpl$addDomains$2(DomainsStorageImpl domainsStorageImpl, List<String> list, Continuation<? super DomainsStorageImpl$addDomains$2> continuation) {
        super(2, continuation);
        this.this$0 = domainsStorageImpl;
        this.$domains = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DomainsStorageImpl$addDomains$2(this.this$0, this.$domains, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DomainsStorageImpl domainsStorageImpl;
        InterfaceC18492a interfaceC18492a;
        List<String> list;
        Set set;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18492a interfaceC18492a2 = this.this$0.f17341b;
            domainsStorageImpl = this.this$0;
            List<String> list2 = this.$domains;
            this.L$0 = interfaceC18492a2;
            this.L$1 = domainsStorageImpl;
            this.L$2 = list2;
            this.label = 1;
            if (interfaceC18492a2.mo12825g(null, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            interfaceC18492a = interfaceC18492a2;
            list = list2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$2;
            domainsStorageImpl = (DomainsStorageImpl) this.L$1;
            interfaceC18492a = (InterfaceC18492a) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            domainsStorageImpl.m20239g();
            Set set2 = domainsStorageImpl.f17342c;
            if (set2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("domainsSet");
                set2 = null;
            }
            set2.addAll(list);
            C14059a c14059a = domainsStorageImpl.f17340a;
            Set set3 = domainsStorageImpl.f17342c;
            if (set3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("domainsSet");
                set = null;
            } else {
                set = set3;
            }
            c14059a.m49714k("cookie_domain_list", CollectionsKt.joinToString$default(set, FixedSizeBlockingDeque.SEPERATOR_1, null, null, 0, null, null, 62, null));
            Unit unit = Unit.INSTANCE;
            interfaceC18492a.mo12826h(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            interfaceC18492a.mo12826h(null);
            throw th2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((DomainsStorageImpl$addDomains$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
