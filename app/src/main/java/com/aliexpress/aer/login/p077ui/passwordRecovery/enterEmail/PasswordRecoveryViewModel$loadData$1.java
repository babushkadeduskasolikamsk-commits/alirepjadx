package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import com.aliexpress.aer.login.tools.data.models.LoginConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18468s0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$loadData$1", m58029f = "PasswordRecoveryViewModel.kt", m58030i = {}, m58031l = {85}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class PasswordRecoveryViewModel$loadData$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PasswordRecoveryViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/login/tools/data/models/LoginConfig;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/login/tools/data/models/LoginConfig;"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$loadData$1$1", m58029f = "PasswordRecoveryViewModel.kt", m58030i = {}, m58031l = {85}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryViewModel$loadData$1$1 */
    public static final class C64761 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super LoginConfig>, Object> {
        int label;
        final /* synthetic */ PasswordRecoveryViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C64761(PasswordRecoveryViewModel passwordRecoveryViewModel, Continuation<? super C64761> continuation) {
            super(2, continuation);
            this.this$0 = passwordRecoveryViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C64761(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            PasswordRecoveryViewModel passwordRecoveryViewModel = this.this$0;
            this.label = 1;
            Object objM25347m0 = passwordRecoveryViewModel.m25347m0(this);
            return objM25347m0 == coroutine_suspended ? coroutine_suspended : objM25347m0;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super LoginConfig> continuation) {
            return ((C64761) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryViewModel$loadData$1(PasswordRecoveryViewModel passwordRecoveryViewModel, Continuation<? super PasswordRecoveryViewModel$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = passwordRecoveryViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PasswordRecoveryViewModel$loadData$1 passwordRecoveryViewModel$loadData$1 = new PasswordRecoveryViewModel$loadData$1(this.this$0, continuation);
        passwordRecoveryViewModel$loadData$1.L$0 = obj;
        return passwordRecoveryViewModel$loadData$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listEmptyList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18468s0 interfaceC18468s0M59114b = AbstractC18431j.m59114b((InterfaceC18448n0) this.L$0, null, null, new C64761(this.this$0, null), 3, null);
            this.label = 1;
            obj = interfaceC18468s0M59114b.mo59218k(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        PasswordRecoveryViewModel passwordRecoveryViewModel = this.this$0;
        LoginConfig loginConfig = (LoginConfig) obj;
        if (loginConfig == null || (listEmptyList = loginConfig.getPopularEmailDomains()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        passwordRecoveryViewModel.f21133o = listEmptyList;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((PasswordRecoveryViewModel$loadData$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
