package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.kernel.design.errorviews.ErrorScreenView;
import com.aliexpress.aer.kernel.design.progress.CircularProgressView;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.InterfaceC7009i;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18308h1;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$initScreenStateCollectors$2", m58029f = "EnterPhoneV2Fragment.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class EnterPhoneV2Fragment$initScreenStateCollectors$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EnterPhoneV2Fragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$initScreenStateCollectors$2$1", m58029f = "EnterPhoneV2Fragment.kt", m58030i = {}, m58031l = {113}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$initScreenStateCollectors$2$1 */
    public static final class C70001 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EnterPhoneV2Fragment this$0;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$initScreenStateCollectors$2$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ EnterPhoneV2Fragment f22045a;

            public a(EnterPhoneV2Fragment enterPhoneV2Fragment) {
                this.f22045a = enterPhoneV2Fragment;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC7009i interfaceC7009i, Continuation continuation) {
                ConstraintLayout mainContainer = this.f22045a.m26682s5().f66957e;
                Intrinsics.checkNotNullExpressionValue(mainContainer, "mainContainer");
                boolean z11 = interfaceC7009i instanceof InterfaceC7009i.c;
                mainContainer.setVisibility(z11 ? 0 : 8);
                CircularProgressView progressBar = this.f22045a.m26682s5().f66960h;
                Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
                progressBar.setVisibility(interfaceC7009i instanceof InterfaceC7009i.b ? 0 : 8);
                ErrorScreenView errorView = this.f22045a.m26682s5().f66955c;
                Intrinsics.checkNotNullExpressionValue(errorView, "errorView");
                errorView.setVisibility(interfaceC7009i instanceof InterfaceC7009i.a ? 0 : 8);
                if (z11) {
                    this.f22045a.m26686w5((InterfaceC7009i.c) interfaceC7009i);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C70001(EnterPhoneV2Fragment enterPhoneV2Fragment, Continuation<? super C70001> continuation) {
            super(2, continuation);
            this.this$0 = enterPhoneV2Fragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C70001(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18308h1 interfaceC18308h1M26712a0 = this.this$0.m26684u5().m26712a0();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18308h1M26712a0.mo7947a(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C70001) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterPhoneV2Fragment$initScreenStateCollectors$2(EnterPhoneV2Fragment enterPhoneV2Fragment, Continuation<? super EnterPhoneV2Fragment$initScreenStateCollectors$2> continuation) {
        super(2, continuation);
        this.this$0 = enterPhoneV2Fragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterPhoneV2Fragment$initScreenStateCollectors$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            EnterPhoneV2Fragment enterPhoneV2Fragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            C70001 c70001 = new C70001(enterPhoneV2Fragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(enterPhoneV2Fragment, state, c70001, this) == coroutine_suspended) {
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
        return ((EnterPhoneV2Fragment$initScreenStateCollectors$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
