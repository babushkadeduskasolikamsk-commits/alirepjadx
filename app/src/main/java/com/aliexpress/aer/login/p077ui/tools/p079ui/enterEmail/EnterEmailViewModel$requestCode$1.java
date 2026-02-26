package com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail;

import com.aliexpress.aer.core.utils.summer.LoadingViewKt;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.AbstractC6948r;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterEmail.AbstractC6949s;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import uk.InterfaceC22258c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailViewModel$requestCode$1", m58029f = "EnterEmailViewModel.kt", m58030i = {}, m58031l = {91}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class EnterEmailViewModel$requestCode$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    int label;
    final /* synthetic */ EnterEmailViewModel this$0;

    @Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailViewModel$requestCode$1$1", m58029f = "EnterEmailViewModel.kt", m58030i = {}, m58031l = {92}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterEmail.EnterEmailViewModel$requestCode$1$1 */
    public static final class C69301 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        final /* synthetic */ String $flowSessionId;
        int label;
        final /* synthetic */ EnterEmailViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C69301(EnterEmailViewModel enterEmailViewModel, String str, String str2, Continuation<? super C69301> continuation) {
            super(1, continuation);
            this.this$0 = enterEmailViewModel;
            this.$email = str;
            this.$flowSessionId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C69301(this.this$0, this.$email, this.$flowSessionId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                AbstractC18385i0 abstractC18385i0M59437b = C18527z0.m59437b();
                EnterEmailViewModel$requestCode$1$1$result$1 enterEmailViewModel$requestCode$1$1$result$1 = new EnterEmailViewModel$requestCode$1$1$result$1(this.this$0, this.$flowSessionId, this.$email, null);
                this.label = 1;
                obj = AbstractC18380h.m58946g(abstractC18385i0M59437b, enterEmailViewModel$requestCode$1$1$result$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            InterfaceC22258c.a aVar = (InterfaceC22258c.a) obj;
            if (aVar instanceof InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a) {
                InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a c23840a = (InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.C23840a) aVar;
                this.this$0.f21909j.mo25993d(c23840a.m70914a());
                this.this$0.mo19562h().mo26493k1(new AbstractC6948r.a(c23840a.m70914a()));
            } else if (aVar instanceof InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.b) {
                InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.b bVar = (InterfaceC22258c.a.AbstractC23838a.AbstractC23839a.b) aVar;
                this.this$0.f21909j.mo25993d(bVar.m70914a());
                this.this$0.mo19562h().mo26492d().invoke(new AbstractC6949s.a(bVar.m70914a()));
            } else if (aVar instanceof InterfaceC22258c.a.AbstractC23838a.b) {
                InterfaceC22258c.a.AbstractC23838a.b bVar2 = (InterfaceC22258c.a.AbstractC23838a.b) aVar;
                this.this$0.f21909j.mo25993d(bVar2.m70914a());
                this.this$0.mo19562h().mo26492d().invoke(new AbstractC6949s.a(bVar2.m70914a()));
            } else if (aVar instanceof InterfaceC22258c.a.AbstractC23838a.c) {
                InterfaceC22258c.a.AbstractC23838a.c cVar = (InterfaceC22258c.a.AbstractC23838a.c) aVar;
                this.this$0.f21909j.mo25993d(cVar.m70914a());
                this.this$0.mo19562h().mo26492d().invoke(new AbstractC6949s.a(cVar.m70914a()));
            } else {
                if (!(aVar instanceof InterfaceC22258c.a.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.this$0.f21909j.mo25994e();
                this.this$0.m26512o0(this.$email, ((InterfaceC22258c.a.b) aVar).m70915a());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C69301) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterEmailViewModel$requestCode$1(EnterEmailViewModel enterEmailViewModel, String str, Continuation<? super EnterEmailViewModel$requestCode$1> continuation) {
        super(2, continuation);
        this.this$0 = enterEmailViewModel;
        this.$email = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterEmailViewModel$requestCode$1(this.this$0, this.$email, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.this$0.f21911l;
            if (str == null) {
                return Unit.INSTANCE;
            }
            this.this$0.mo19562h().mo26493k1(null);
            EnterEmailViewModel enterEmailViewModel = this.this$0;
            C69301 c69301 = new C69301(enterEmailViewModel, this.$email, str, null);
            this.label = 1;
            if (LoadingViewKt.m21587e(enterEmailViewModel, c69301, this) == coroutine_suspended) {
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
        return ((EnterEmailViewModel$requestCode$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
