package com.aliexpress.aer.core.mixer.experimental.view;

import android.widget.ImageView;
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
import kotlinx.coroutines.flow.InterfaceC18287a1;
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetFragment$onViewCreated$4", m58029f = "AerMixerBottomSheetFragment.kt", m58030i = {}, m58031l = {204}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AerMixerBottomSheetFragment$onViewCreated$4 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AerMixerBottomSheetFragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetFragment$onViewCreated$4$1", m58029f = "AerMixerBottomSheetFragment.kt", m58030i = {}, m58031l = {205}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetFragment$onViewCreated$4$1 */
    public static final class C49791 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AerMixerBottomSheetFragment this$0;

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetFragment$onViewCreated$4$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ AerMixerBottomSheetFragment f17612a;

            public a(AerMixerBottomSheetFragment aerMixerBottomSheetFragment) {
                this.f17612a = aerMixerBottomSheetFragment;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Unit unit, Continuation continuation) {
                if (!this.f17612a.m20629T5()) {
                    return Unit.INSTANCE;
                }
                ImageView imageViewM69198x5 = this.f17612a.m69198x5();
                if (imageViewM69198x5 != null) {
                    imageViewM69198x5.setVisibility(this.f17612a.mo17727z0().mo20759e().size() <= 1 ? 8 : 0);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C49791(AerMixerBottomSheetFragment aerMixerBottomSheetFragment, Continuation<? super C49791> continuation) {
            super(2, continuation);
            this.this$0 = aerMixerBottomSheetFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C49791(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18287a1 interfaceC18287a1Mo20756b = this.this$0.mo17727z0().mo20756b();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18287a1Mo20756b.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C49791) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerMixerBottomSheetFragment$onViewCreated$4(AerMixerBottomSheetFragment aerMixerBottomSheetFragment, Continuation<? super AerMixerBottomSheetFragment$onViewCreated$4> continuation) {
        super(2, continuation);
        this.this$0 = aerMixerBottomSheetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AerMixerBottomSheetFragment$onViewCreated$4(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AerMixerBottomSheetFragment aerMixerBottomSheetFragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.CREATED;
            C49791 c49791 = new C49791(aerMixerBottomSheetFragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(aerMixerBottomSheetFragment, state, c49791, this) == coroutine_suspended) {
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
        return ((AerMixerBottomSheetFragment$onViewCreated$4) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
