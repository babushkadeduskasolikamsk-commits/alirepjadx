package com.aliexpress.aer.change.p068ui.chooseVerificationMethod;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.change.data.models.InitVerifyConfigResponse;
import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel$requestCode$1", m58029f = "ChooseVerificationMethodViewModel.kt", m58030i = {}, m58031l = {106}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChooseVerificationMethodViewModel$requestCode$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InitVerifyConfigResponse.Flow $selectedFlow;
    int label;
    final /* synthetic */ ChooseVerificationMethodViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel$requestCode$1$1", m58029f = "ChooseVerificationMethodViewModel.kt", m58030i = {}, m58031l = {107, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel$requestCode$1$1 */
    public static final class C46561 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ InitVerifyConfigResponse.Flow $selectedFlow;
        int label;
        final /* synthetic */ ChooseVerificationMethodViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C46561(ChooseVerificationMethodViewModel chooseVerificationMethodViewModel, InitVerifyConfigResponse.Flow flow, Continuation<? super C46561> continuation) {
            super(1, continuation);
            this.this$0 = chooseVerificationMethodViewModel;
            this.$selectedFlow = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C46561(this.this$0, this.$selectedFlow, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
        
            if (kotlinx.coroutines.DelayKt.m58190b(500, r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r5)
                goto L9b
            L13:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1b:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3a
            L1f:
                kotlin.ResultKt.throwOnFailure(r5)
                com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel r5 = r4.this$0
                com.aliexpress.aer.change.data.repositories.b r5 = com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModel.m19556f0(r5)
                com.aliexpress.aer.change.data.models.InitVerifyConfigResponse$Flow r1 = r4.$selectedFlow
                com.aliexpress.aer.login.tools.dto.VerificationChannel r1 = r1.getChannel()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                r4.label = r3
                java.lang.Object r5 = r5.mo19469a(r1, r4)
                if (r5 != r0) goto L3a
                goto L57
            L3a:
                com.aliexpress.aer.change.data.repositories.b$a r5 = (com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a) r5
                boolean r1 = r5 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.c
                if (r1 == 0) goto L58
                com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel r1 = r4.this$0
                com.aliexpress.aer.change.data.repositories.b$a$c r5 = (com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.c) r5
                com.aliexpress.aer.login.ui.tools.data.models.RequestCodeResult r5 = r5.m19489a()
                com.aliexpress.aer.change.data.models.InitVerifyConfigResponse$Flow r3 = r4.$selectedFlow
                com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModel.m19558h0(r1, r5, r3)
                r4.label = r2
                r1 = 500(0x1f4, double:2.47E-321)
                java.lang.Object r5 = kotlinx.coroutines.DelayKt.m58190b(r1, r4)
                if (r5 != r0) goto L9b
            L57:
                return r0
            L58:
                boolean r0 = r5 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.C23542a
                if (r0 == 0) goto L6c
                com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel r0 = r4.this$0
                com.aliexpress.aer.change.ui.chooseVerificationMethod.l r0 = r0.mo19562h()
                com.aliexpress.aer.change.data.repositories.b$a$a r5 = (com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.C23542a) r5
                java.lang.String r5 = r5.m19487a()
                r0.mo19545T(r5)
                goto L9b
            L6c:
                boolean r0 = r5 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.d
                if (r0 == 0) goto L80
                com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel r0 = r4.this$0
                com.aliexpress.aer.change.ui.chooseVerificationMethod.l r0 = r0.mo19562h()
                com.aliexpress.aer.change.data.repositories.b$a$d r5 = (com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.d) r5
                java.lang.String r5 = r5.m19490a()
                r0.mo19545T(r5)
                goto L9b
            L80:
                boolean r0 = r5 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.b
                if (r0 == 0) goto L9e
                com.aliexpress.aer.change.ui.chooseVerificationMethod.ChooseVerificationMethodViewModel r0 = r4.this$0
                com.aliexpress.aer.change.ui.chooseVerificationMethod.l r0 = r0.mo19562h()
                com.aliexpress.aer.change.data.repositories.b$a$b r5 = (com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.b) r5
                java.lang.Exception r5 = r5.m19488a()
                if (r5 == 0) goto L97
                java.lang.String r5 = r5.getMessage()
                goto L98
            L97:
                r5 = 0
            L98:
                r0.mo19545T(r5)
            L9b:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L9e:
                kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
                r5.<init>()
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.change.p068ui.chooseVerificationMethod.ChooseVerificationMethodViewModel$requestCode$1.C46561.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C46561) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseVerificationMethodViewModel$requestCode$1(ChooseVerificationMethodViewModel chooseVerificationMethodViewModel, InitVerifyConfigResponse.Flow flow, Continuation<? super ChooseVerificationMethodViewModel$requestCode$1> continuation) {
        super(2, continuation);
        this.this$0 = chooseVerificationMethodViewModel;
        this.$selectedFlow = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseVerificationMethodViewModel$requestCode$1(this.this$0, this.$selectedFlow, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.mo19562h().mo19545T(null);
            ChooseVerificationMethodViewModel chooseVerificationMethodViewModel = this.this$0;
            C46561 c46561 = new C46561(chooseVerificationMethodViewModel, this.$selectedFlow, null);
            this.label = 1;
            if (LoadingViewKt.m21587e(chooseVerificationMethodViewModel, c46561, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ChooseVerificationMethodViewModel$requestCode$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
