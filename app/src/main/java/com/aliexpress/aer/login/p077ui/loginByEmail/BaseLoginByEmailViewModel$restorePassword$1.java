package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.InterfaceC6457p;
import com.aliexpress.aer.login.p077ui.loginByEmail.BaseLoginByEmailViewModel$restorePassword$1;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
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
import p301ik.InterfaceC15406a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.BaseLoginByEmailViewModel$restorePassword$1", m58029f = "BaseLoginByEmailViewModel.kt", m58030i = {}, m58031l = {168}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class BaseLoginByEmailViewModel$restorePassword$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    int label;
    final /* synthetic */ BaseLoginByEmailViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.BaseLoginByEmailViewModel$restorePassword$1$1", m58029f = "BaseLoginByEmailViewModel.kt", m58030i = {}, m58031l = {169}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.loginByEmail.BaseLoginByEmailViewModel$restorePassword$1$1 */
    public static final class C58591 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        int label;
        final /* synthetic */ BaseLoginByEmailViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C58591(BaseLoginByEmailViewModel baseLoginByEmailViewModel, String str, Continuation<? super C58591> continuation) {
            super(1, continuation);
            this.this$0 = baseLoginByEmailViewModel;
            this.$email = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ProcessUseCase.AbstractC5719a abstractC5719a, InterfaceC15406a interfaceC15406a) {
            ((ProcessUseCase.AbstractC5719a.g) abstractC5719a).m23140c().invoke(interfaceC15406a);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C58591(this.this$0, this.$email, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C58591 c58591;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                ProcessUseCase processUseCaseM23545l0 = this.this$0.m23545l0();
                ProcessStateRequestBody.ProcessType processType = ProcessStateRequestBody.ProcessType.RECOVER_PASSWORD;
                String str = this.$email;
                this.label = 1;
                c58591 = this;
                obj = ProcessUseCase.m23123u(processUseCaseM23545l0, processType, str, null, null, null, null, c58591, 60, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                c58591 = this;
            }
            final ProcessUseCase.AbstractC5719a abstractC5719a = (ProcessUseCase.AbstractC5719a) obj;
            if (abstractC5719a instanceof ProcessUseCase.AbstractC5719a.g) {
                ((InterfaceC6457p) c58591.this$0.mo19562h()).getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return BaseLoginByEmailViewModel$restorePassword$1.C58591.invokeSuspend$lambda$0(abstractC5719a, (InterfaceC15406a) obj2);
                    }
                });
            } else {
                c58591.this$0.m23539v0();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C58591) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoginByEmailViewModel$restorePassword$1(BaseLoginByEmailViewModel baseLoginByEmailViewModel, String str, Continuation<? super BaseLoginByEmailViewModel$restorePassword$1> continuation) {
        super(2, continuation);
        this.this$0 = baseLoginByEmailViewModel;
        this.$email = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseLoginByEmailViewModel$restorePassword$1(this.this$0, this.$email, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            BaseLoginByEmailViewModel baseLoginByEmailViewModel = this.this$0;
            C58591 c58591 = new C58591(baseLoginByEmailViewModel, this.$email, null);
            this.label = 1;
            if (LoadingViewKt.m21587e(baseLoginByEmailViewModel, c58591, this) == coroutine_suspended) {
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
        return ((BaseLoginByEmailViewModel$restorePassword$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
