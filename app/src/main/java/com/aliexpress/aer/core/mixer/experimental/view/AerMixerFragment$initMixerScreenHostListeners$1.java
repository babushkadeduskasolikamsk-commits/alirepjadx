package com.aliexpress.aer.core.mixer.experimental.view;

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
import kotlinx.coroutines.flow.InterfaceC18367v0;
import p364kf.C17759a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$initMixerScreenHostListeners$1", m58029f = "AerMixerFragment.kt", m58030i = {}, m58031l = {442}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AerMixerFragment$initMixerScreenHostListeners$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC5091o0 $mixerNavigationController;
    int label;
    final /* synthetic */ AerMixerFragment this$0;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$initMixerScreenHostListeners$1$a */
    public static final class C4985a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ AerMixerFragment f17646a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC5091o0 f17647b;

        public C4985a(AerMixerFragment aerMixerFragment, InterfaceC5091o0 interfaceC5091o0) {
            this.f17646a = aerMixerFragment;
            this.f17647b = interfaceC5091o0;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Unit unit, Continuation continuation) {
            if (C17759a.m57808F0()) {
                this.f17646a.mo20627C0().mo20995d();
            } else {
                InterfaceC5091o0 interfaceC5091o0 = this.f17647b;
                if (interfaceC5091o0 != null) {
                    interfaceC5091o0.mo20760f();
                } else {
                    this.f17646a.m9613p4().onBackPressed();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerMixerFragment$initMixerScreenHostListeners$1(AerMixerFragment aerMixerFragment, InterfaceC5091o0 interfaceC5091o0, Continuation<? super AerMixerFragment$initMixerScreenHostListeners$1> continuation) {
        super(2, continuation);
        this.this$0 = aerMixerFragment;
        this.$mixerNavigationController = interfaceC5091o0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AerMixerFragment$initMixerScreenHostListeners$1(this.this$0, this.$mixerNavigationController, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18367v0 interfaceC18367v0M20560n1 = this.this$0.mo20682Q5().m20560n1();
            C4985a c4985a = new C4985a(this.this$0, this.$mixerNavigationController);
            this.label = 1;
            if (interfaceC18367v0M20560n1.mo7947a(c4985a, this) == coroutine_suspended) {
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
        return ((AerMixerFragment$initMixerScreenHostListeners$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
