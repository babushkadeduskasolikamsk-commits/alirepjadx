package com.aliexpress.aer.notifications.settings.platform.presentation.p081ui;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import p560rm.AbstractC20850b;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$loadItems$1", m58029f = "NotificationSettingsFragment.kt", m58030i = {}, m58031l = {158}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NotificationSettingsFragment$loadItems$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ NotificationSettingsFragment this$0;

    /* renamed from: com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$loadItems$1$a */
    public static final class C7167a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ NotificationSettingsFragment f22554a;

        public C7167a(NotificationSettingsFragment notificationSettingsFragment) {
            this.f22554a = notificationSettingsFragment;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC20850b abstractC20850b, Continuation continuation) {
            if (abstractC20850b instanceof AbstractC20850b.b) {
                this.f22554a.m27338A5((List) ((AbstractC20850b.b) abstractC20850b).m66731a());
            } else {
                if (!(abstractC20850b instanceof AbstractC20850b.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.f22554a.m27348z5(((AbstractC20850b.a) abstractC20850b).m66730a());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationSettingsFragment$loadItems$1(NotificationSettingsFragment notificationSettingsFragment, Continuation<? super NotificationSettingsFragment$loadItems$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationSettingsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationSettingsFragment$loadItems$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18294d interfaceC18294dM27368e0 = this.this$0.m27342s5().m27368e0();
            C7167a c7167a = new C7167a(this.this$0);
            this.label = 1;
            if (interfaceC18294dM27368e0.mo7947a(c7167a, this) == coroutine_suspended) {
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
        return ((NotificationSettingsFragment$loadItems$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
