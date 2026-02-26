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

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$subscribeToCloseFlow$1", m58029f = "AerMixerFragment.kt", m58030i = {}, m58031l = {474}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AerMixerFragment$subscribeToCloseFlow$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC5091o0 $mixerNavigationController;
    int label;
    final /* synthetic */ AerMixerFragment this$0;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$subscribeToCloseFlow$1$a */
    public static final class C4988a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ AerMixerFragment f17651a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC5091o0 f17652b;

        public C4988a(AerMixerFragment aerMixerFragment, InterfaceC5091o0 interfaceC5091o0) {
            this.f17651a = aerMixerFragment;
            this.f17652b = interfaceC5091o0;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(kotlin.Unit r2, kotlin.coroutines.Continuation r3) {
            /*
                r1 = this;
                boolean r2 = p364kf.C17759a.m57808F0()
                if (r2 == 0) goto L1e
                com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r2 = r1.f17651a
                com.aliexpress.aer.core.navigation.presenter.d r2 = r2.mo20627C0()
                boolean r2 = r2.mo21004m()
                if (r2 != 0) goto L1b
                com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r2 = r1.f17651a
                com.aliexpress.aer.core.navigation.presenter.d r2 = r2.mo20627C0()
                r2.mo21005n()
            L1b:
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                return r2
            L1e:
                com.aliexpress.aer.core.toggle.legacy.a r2 = com.aliexpress.aer.core.utils.C5291c.m21532o()
                boolean r2 = r2.m21498c()
                java.lang.String r3 = "requireActivity(...)"
                if (r2 == 0) goto L5b
                com.aliexpress.aer.core.mixer.experimental.view.o0 r2 = r1.f17652b
                if (r2 != 0) goto L47
                com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r2 = r1.f17651a
                androidx.fragment.app.FragmentActivity r2 = r2.m9613p4()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
                boolean r2 = p271hi.AbstractC15142f.m52873a(r2)
                if (r2 == 0) goto L47
                com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r2 = r1.f17651a
                androidx.fragment.app.FragmentActivity r2 = r2.m9613p4()
                r2.onBackPressed()
                goto L58
            L47:
                com.aliexpress.aer.core.mixer.experimental.view.o0 r2 = r1.f17652b
                if (r2 == 0) goto L4f
                r2.mo20761g()
                goto L58
            L4f:
                com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r2 = r1.f17651a
                androidx.fragment.app.FragmentActivity r2 = r2.m9613p4()
                r2.onBackPressed()
            L58:
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                return r2
            L5b:
                com.aliexpress.aer.core.toggle.legacy.a r2 = com.aliexpress.aer.core.utils.C5291c.m21537t()
                boolean r2 = r2.m21498c()
                com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r0 = r1.f17651a
                androidx.fragment.app.FragmentActivity r0 = r0.m9613p4()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
                boolean r3 = p271hi.AbstractC15142f.m52873a(r0)
                if (r3 == 0) goto L7c
                if (r2 == 0) goto L7c
                com.aliexpress.aer.core.mixer.experimental.view.o0 r2 = r1.f17652b
                if (r2 == 0) goto L8d
                r2.mo20760f()
                goto L8d
            L7c:
                com.aliexpress.aer.core.mixer.experimental.view.o0 r2 = r1.f17652b
                if (r2 == 0) goto L84
                r2.mo20761g()
                goto L8d
            L84:
                com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r2 = r1.f17651a
                androidx.fragment.app.FragmentActivity r2 = r2.m9613p4()
                r2.onBackPressed()
            L8d:
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$subscribeToCloseFlow$1.C4988a.emit(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerMixerFragment$subscribeToCloseFlow$1(AerMixerFragment aerMixerFragment, InterfaceC5091o0 interfaceC5091o0, Continuation<? super AerMixerFragment$subscribeToCloseFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = aerMixerFragment;
        this.$mixerNavigationController = interfaceC5091o0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AerMixerFragment$subscribeToCloseFlow$1(this.this$0, this.$mixerNavigationController, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18367v0 interfaceC18367v0M20559m1 = this.this$0.mo20682Q5().m20559m1();
            C4988a c4988a = new C4988a(this.this$0, this.$mixerNavigationController);
            this.label = 1;
            if (interfaceC18367v0M20559m1.mo7947a(c4988a, this) == coroutine_suspended) {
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
        return ((AerMixerFragment$subscribeToCloseFlow$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
