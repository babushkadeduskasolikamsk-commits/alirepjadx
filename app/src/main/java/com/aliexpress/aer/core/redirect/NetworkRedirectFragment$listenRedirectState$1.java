package com.aliexpress.aer.core.redirect;

import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import com.aliexpress.aer.core.navigation.tracer.NavigationTracer;
import com.aliexpress.aer.core.redirect.NetworkRedirectViewModel;
import com.aliexpress.aer.kernel.design.errorviews.AbstractC5593a;
import com.aliexpress.service.nav.Nav;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.core.redirect.NetworkRedirectFragment$listenRedirectState$1", m58029f = "NetworkRedirectFragment.kt", m58030i = {}, m58031l = {40}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NetworkRedirectFragment$listenRedirectState$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ NetworkRedirectFragment this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.core.redirect.NetworkRedirectFragment$listenRedirectState$1$1", m58029f = "NetworkRedirectFragment.kt", m58030i = {}, m58031l = {41}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectFragment$listenRedirectState$1$1 */
    public static final class C52371 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ NetworkRedirectFragment this$0;

        /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectFragment$listenRedirectState$1$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ NetworkRedirectFragment f18164a;

            public a(NetworkRedirectFragment networkRedirectFragment) {
                this.f18164a = networkRedirectFragment;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(NetworkRedirectViewModel.InterfaceC5242b interfaceC5242b, Continuation continuation) {
                if (interfaceC5242b instanceof NetworkRedirectViewModel.InterfaceC5242b.b) {
                    this.f18164a.m21386a5();
                } else if (interfaceC5242b instanceof NetworkRedirectViewModel.InterfaceC5242b.c) {
                    this.f18164a.m21385Z4();
                } else if (interfaceC5242b instanceof NetworkRedirectViewModel.InterfaceC5242b.a) {
                    this.f18164a.m21384Y4(AbstractC5593a.i.f19131b);
                } else if (interfaceC5242b instanceof NetworkRedirectViewModel.InterfaceC5242b.d) {
                    FragmentActivity fragmentActivityM9613p4 = this.f18164a.m9613p4();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
                    NavigationTracer.m21120v(fragmentActivityM9613p4, ((NetworkRedirectViewModel.InterfaceC5242b.d) interfaceC5242b).m21433a(), false, 4, null);
                } else {
                    if (!(interfaceC5242b instanceof NetworkRedirectViewModel.InterfaceC5242b.e)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (Nav.m30740h(this.f18164a.m9576d2()).m30756J(268435456).m30750D(this.f18164a.m21387S4(((NetworkRedirectViewModel.InterfaceC5242b.e) interfaceC5242b).m21434a()))) {
                        FragmentActivity fragmentActivityM9576d2 = this.f18164a.m9576d2();
                        if (fragmentActivityM9576d2 != null) {
                            fragmentActivityM9576d2.finish();
                        }
                    } else {
                        this.f18164a.m21384Y4(AbstractC5593a.i.f19131b);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C52371(NetworkRedirectFragment networkRedirectFragment, Continuation<? super C52371> continuation) {
            super(2, continuation);
            this.this$0 = networkRedirectFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C52371(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18308h1 interfaceC18308h1M21428i0 = this.this$0.m21380U4().m21428i0();
                a aVar = new a(this.this$0);
                this.label = 1;
                if (interfaceC18308h1M21428i0.mo7947a(aVar, this) == coroutine_suspended) {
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
            return ((C52371) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkRedirectFragment$listenRedirectState$1(NetworkRedirectFragment networkRedirectFragment, Continuation<? super NetworkRedirectFragment$listenRedirectState$1> continuation) {
        super(2, continuation);
        this.this$0 = networkRedirectFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkRedirectFragment$listenRedirectState$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            NetworkRedirectFragment networkRedirectFragment = this.this$0;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            C52371 c52371 = new C52371(networkRedirectFragment, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(networkRedirectFragment, state, c52371, this) == coroutine_suspended) {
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
        return ((NetworkRedirectFragment$listenRedirectState$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
