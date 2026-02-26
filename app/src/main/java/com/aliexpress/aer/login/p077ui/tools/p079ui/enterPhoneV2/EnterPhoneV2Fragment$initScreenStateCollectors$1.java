package com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2;

import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import com.aliexpress.aer.kernel.design.input.FreshInput;
import com.aliexpress.aer.login.p077ui.tools.p079ui.enterPhoneV2.EnterPhoneV2Fragment$initScreenStateCollectors$1;
import java.util.List;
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
import pk.AbstractC20238i;
import pk.C20233d;
import pk.C20237h;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$initScreenStateCollectors$1", m58029f = "EnterPhoneV2Fragment.kt", m58030i = {}, m58031l = {100}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class EnterPhoneV2Fragment$initScreenStateCollectors$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EnterPhoneV2Fragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$initScreenStateCollectors$1$1", m58029f = "EnterPhoneV2Fragment.kt", m58030i = {}, m58031l = {101}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$initScreenStateCollectors$1$1 */
    public static final class C69991 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EnterPhoneV2Fragment this$0;

        /* renamed from: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.EnterPhoneV2Fragment$initScreenStateCollectors$1$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ EnterPhoneV2Fragment f22044a;

            public a(EnterPhoneV2Fragment enterPhoneV2Fragment) {
                this.f22044a = enterPhoneV2Fragment;
            }

            /* renamed from: g */
            public static final void m26697g(EnterPhoneV2Fragment enterPhoneV2Fragment, C20233d phone) {
                Intrinsics.checkNotNullParameter(phone, "phone");
                enterPhoneV2Fragment.m26684u5().m26717g0(phone.m64769b(), phone.m64768a());
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Object emit(List list, Continuation continuation) {
                if (!list.isEmpty()) {
                    FreshInput phoneInput = this.f22044a.m26682s5().f66959g;
                    Intrinsics.checkNotNullExpressionValue(phoneInput, "phoneInput");
                    final EnterPhoneV2Fragment enterPhoneV2Fragment = this.f22044a;
                    AbstractC20238i.m64778a(phoneInput, list, new C20237h.a() { // from class: com.aliexpress.aer.login.ui.tools.ui.enterPhoneV2.g
                        @Override // pk.C20237h.a
                        /* renamed from: a */
                        public final void mo26720a(C20233d c20233d) {
                            EnterPhoneV2Fragment$initScreenStateCollectors$1.C69991.a.m26697g(enterPhoneV2Fragment, c20233d);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C69991(EnterPhoneV2Fragment enterPhoneV2Fragment, Continuation<? super C69991> continuation) {
            super(2, continuation);
            this.this$0 = enterPhoneV2Fragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C69991(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18308h1 interfaceC18308h1M26711Z = this.this$0.m26684u5().m26711Z();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18308h1M26711Z.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C69991) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterPhoneV2Fragment$initScreenStateCollectors$1(EnterPhoneV2Fragment enterPhoneV2Fragment, Continuation<? super EnterPhoneV2Fragment$initScreenStateCollectors$1> continuation) {
        super(2, continuation);
        this.this$0 = enterPhoneV2Fragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterPhoneV2Fragment$initScreenStateCollectors$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            EnterPhoneV2Fragment enterPhoneV2Fragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.STARTED;
            C69991 c69991 = new C69991(enterPhoneV2Fragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(enterPhoneV2Fragment, state, c69991, this) == coroutine_suspended) {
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
        return ((EnterPhoneV2Fragment$initScreenStateCollectors$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
