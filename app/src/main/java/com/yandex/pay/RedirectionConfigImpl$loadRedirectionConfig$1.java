package com.yandex.pay;

import f80.C14455b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.TimeoutKt;

@kotlin.Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.RedirectionConfigImpl$loadRedirectionConfig$1", m58029f = "RedirectionConfigImpl.kt", m58030i = {}, m58031l = {41}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RedirectionConfigImpl$loadRedirectionConfig$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RedirectionConfigImpl this$0;

    @kotlin.Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lf80/b;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lf80/b;"}, m57992k = 3, m57993mv = {2, 0, 0})
    @DebugMetadata(m58028c = "com.yandex.pay.RedirectionConfigImpl$loadRedirectionConfig$1$1", m58029f = "RedirectionConfigImpl.kt", m58030i = {}, m58031l = {60}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    @SourceDebugExtension({"SMAP\nRedirectionConfigImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedirectionConfigImpl.kt\ncom/yandex/pay/RedirectionConfigImpl$loadRedirectionConfig$1$1\n+ 2 UseCase.kt\ncom/yandex/pay/core/mvi/usecases/UseCaseKt\n*L\n1#1,59:1\n15#2:60\n*S KotlinDebug\n*F\n+ 1 RedirectionConfigImpl.kt\ncom/yandex/pay/RedirectionConfigImpl$loadRedirectionConfig$1$1\n*L\n44#1:60\n*E\n"})
    /* renamed from: com.yandex.pay.RedirectionConfigImpl$loadRedirectionConfig$1$1 */
    public static final class C134331 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super C14455b>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        final /* synthetic */ RedirectionConfigImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C134331(RedirectionConfigImpl redirectionConfigImpl, Continuation<? super C134331> continuation) {
            super(2, continuation);
            this.this$0 = redirectionConfigImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C134331(this.this$0, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0047 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003d -> B:13:0x0040). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                int r1 = r6.I$1
                int r3 = r6.I$0
                java.lang.Object r4 = r6.L$0
                com.yandex.pay.RedirectionConfigImpl r4 = (com.yandex.pay.RedirectionConfigImpl) r4
                kotlin.ResultKt.throwOnFailure(r7)
                goto L40
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                com.yandex.pay.RedirectionConfigImpl r7 = r6.this$0
                r1 = 3
                r3 = 0
                r4 = r7
                r1 = 0
                r3 = 3
            L29:
                if (r1 >= r3) goto L47
                com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase r7 = com.yandex.pay.RedirectionConfigImpl.m47885c(r4)
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                r6.L$0 = r4
                r6.I$0 = r3
                r6.I$1 = r1
                r6.label = r2
                java.lang.Object r7 = r7.mo48014a(r5, r6)
                if (r7 != r0) goto L40
                return r0
            L40:
                f80.b r7 = (f80.C14455b) r7
                if (r7 == 0) goto L45
                return r7
            L45:
                int r1 = r1 + r2
                goto L29
            L47:
                r7 = 0
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.RedirectionConfigImpl$loadRedirectionConfig$1.C134331.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super C14455b> continuation) {
            return ((C134331) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedirectionConfigImpl$loadRedirectionConfig$1(RedirectionConfigImpl redirectionConfigImpl, Continuation<? super RedirectionConfigImpl$loadRedirectionConfig$1> continuation) {
        super(2, continuation);
        this.this$0 = redirectionConfigImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RedirectionConfigImpl$loadRedirectionConfig$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RedirectionConfigImpl redirectionConfigImpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            RedirectionConfigImpl redirectionConfigImpl2 = this.this$0;
            C134331 c134331 = new C134331(redirectionConfigImpl2, null);
            this.L$0 = redirectionConfigImpl2;
            this.label = 1;
            Object objM58310e = TimeoutKt.m58310e(1500L, c134331, this);
            if (objM58310e == coroutine_suspended) {
                return coroutine_suspended;
            }
            redirectionConfigImpl = redirectionConfigImpl2;
            obj = objM58310e;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            redirectionConfigImpl = (RedirectionConfigImpl) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        redirectionConfigImpl.f40124d = (C14455b) obj;
        this.this$0.f40123c.mo58744b(Boxing.boxBoolean(true));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((RedirectionConfigImpl$loadRedirectionConfig$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
