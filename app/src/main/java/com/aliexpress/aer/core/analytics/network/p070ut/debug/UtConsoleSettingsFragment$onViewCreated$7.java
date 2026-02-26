package com.aliexpress.aer.core.analytics.network.p070ut.debug;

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
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.network.ut.debug.UtConsoleSettingsFragment$onViewCreated$7", m58029f = "UtConsoleSettingsFragment.kt", m58030i = {}, m58031l = {68}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class UtConsoleSettingsFragment$onViewCreated$7 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ UtConsoleSettingsFragment this$0;

    /* renamed from: com.aliexpress.aer.core.analytics.network.ut.debug.UtConsoleSettingsFragment$onViewCreated$7$a */
    public static final class C4814a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ UtConsoleSettingsFragment f17264a;

        public C4814a(UtConsoleSettingsFragment utConsoleSettingsFragment) {
            this.f17264a = utConsoleSettingsFragment;
        }

        /* renamed from: a */
        public final Object m20096a(boolean z11, Continuation continuation) {
            this.f17264a.m20087b5().f495d.setChecked(z11);
            return Unit.INSTANCE;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return m20096a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UtConsoleSettingsFragment$onViewCreated$7(UtConsoleSettingsFragment utConsoleSettingsFragment, Continuation<? super UtConsoleSettingsFragment$onViewCreated$7> continuation) {
        super(2, continuation);
        this.this$0 = utConsoleSettingsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UtConsoleSettingsFragment$onViewCreated$7(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18308h1 interfaceC18308h1M20116n = C4819e.f17265a.m20116n();
            C4814a c4814a = new C4814a(this.this$0);
            this.label = 1;
            if (interfaceC18308h1M20116n.mo7947a(c4814a, this) == coroutine_suspended) {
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
        return ((UtConsoleSettingsFragment$onViewCreated$7) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
