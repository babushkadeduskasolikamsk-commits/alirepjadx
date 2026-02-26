package com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2;

import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18308h1;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$collectState$1", m58029f = "ChooseVerificationMethodV2Fragment.kt", m58030i = {}, m58031l = {73}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChooseVerificationMethodV2Fragment$collectState$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChooseVerificationMethodV2Fragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$collectState$1$1", m58029f = "ChooseVerificationMethodV2Fragment.kt", m58030i = {}, m58031l = {74}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$collectState$1$1 */
    public static final class C46861 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ChooseVerificationMethodV2Fragment this$0;

        /* renamed from: com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2Fragment$collectState$1$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ ChooseVerificationMethodV2Fragment f16946a;

            public a(ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment) {
                this.f16946a = chooseVerificationMethodV2Fragment;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC4696j interfaceC4696j, Continuation continuation) {
                this.f16946a.m19601B5(interfaceC4696j);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C46861(ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment, Continuation<? super C46861> continuation) {
            super(2, continuation);
            this.this$0 = chooseVerificationMethodV2Fragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C46861(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18308h1 interfaceC18308h1M19629s = this.this$0.m19610z5().m19629s();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18308h1M19629s.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C46861) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseVerificationMethodV2Fragment$collectState$1(ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment, Continuation<? super ChooseVerificationMethodV2Fragment$collectState$1> continuation) {
        super(2, continuation);
        this.this$0 = chooseVerificationMethodV2Fragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseVerificationMethodV2Fragment$collectState$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            ChooseVerificationMethodV2Fragment chooseVerificationMethodV2Fragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            C46861 c46861 = new C46861(chooseVerificationMethodV2Fragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(chooseVerificationMethodV2Fragment, state, c46861, this) == coroutine_suspended) {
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
        return ((ChooseVerificationMethodV2Fragment$collectState$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
