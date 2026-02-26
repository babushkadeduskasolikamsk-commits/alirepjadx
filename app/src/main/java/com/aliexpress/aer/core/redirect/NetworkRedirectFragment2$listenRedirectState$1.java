package com.aliexpress.aer.core.redirect;

import android.content.Intent;
import android.net.Uri;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.aer.core.navigation.tracer.NavigationTracer;
import com.aliexpress.aer.core.redirect.NetworkRedirectFragment2;
import com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$listenRedirectState$1;
import com.aliexpress.aer.core.redirect.NetworkRedirectViewModel;
import com.aliexpress.aer.kernel.design.errorviews.AbstractC5593a;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import s30.C21415i;
import sg.InterfaceC21538e;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$listenRedirectState$1", m58029f = "NetworkRedirectFragment2.kt", m58030i = {}, m58031l = {C16177c9.f47438O}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NetworkRedirectFragment2$listenRedirectState$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ NetworkRedirectFragment2 this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$listenRedirectState$1$1", m58029f = "NetworkRedirectFragment2.kt", m58030i = {}, m58031l = {43}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$listenRedirectState$1$1 */
    public static final class C52401 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ NetworkRedirectFragment2 this$0;

        /* renamed from: com.aliexpress.aer.core.redirect.NetworkRedirectFragment2$listenRedirectState$1$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ NetworkRedirectFragment2 f18169a;

            public a(NetworkRedirectFragment2 networkRedirectFragment2) {
                this.f18169a = networkRedirectFragment2;
            }

            /* renamed from: g */
            public static final void m21407g(NetworkRedirectFragment2 networkRedirectFragment2, FragmentActivity fragmentActivity, NetworkRedirectViewModel.InterfaceC5242b interfaceC5242b) {
                networkRedirectFragment2.mo20627C0().mo20995d();
                if (fragmentActivity.isFinishing()) {
                    Intent intent = new Intent();
                    intent.setPackage(fragmentActivity.getPackageName());
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(((NetworkRedirectViewModel.InterfaceC5242b.e) interfaceC5242b).m21434a()));
                    fragmentActivity.startActivity(intent);
                    return;
                }
                if (InterfaceC21538e.b.m69139c(networkRedirectFragment2.m20968M4(), ((NetworkRedirectViewModel.InterfaceC5242b.e) interfaceC5242b).m21434a(), null, null, 6, null)) {
                    return;
                }
                C21415i c21415iM68740b = C21415i.m68740b();
                Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
                AbstractC4882b.m20318f(c21415iM68740b, new NetworkRedirectFragment2.NetworkRedirectNotNavigatedException(), null, 2, null);
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Object emit(final NetworkRedirectViewModel.InterfaceC5242b interfaceC5242b, Continuation continuation) {
                if (interfaceC5242b instanceof NetworkRedirectViewModel.InterfaceC5242b.b) {
                    this.f18169a.m21404b5();
                } else if (interfaceC5242b instanceof NetworkRedirectViewModel.InterfaceC5242b.c) {
                    this.f18169a.m21403a5();
                } else if (interfaceC5242b instanceof NetworkRedirectViewModel.InterfaceC5242b.a) {
                    this.f18169a.m21402Z4(AbstractC5593a.i.f19131b);
                } else if (interfaceC5242b instanceof NetworkRedirectViewModel.InterfaceC5242b.d) {
                    FragmentActivity fragmentActivityM9613p4 = this.f18169a.m9613p4();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
                    NavigationTracer.m21120v(fragmentActivityM9613p4, ((NetworkRedirectViewModel.InterfaceC5242b.d) interfaceC5242b).m21433a(), false, 4, null);
                } else {
                    if (!(interfaceC5242b instanceof NetworkRedirectViewModel.InterfaceC5242b.e)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    final FragmentActivity fragmentActivityM9613p42 = this.f18169a.m9613p4();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p42, "requireActivity(...)");
                    FrameLayout root = this.f18169a.m21399U4().getRoot();
                    final NetworkRedirectFragment2 networkRedirectFragment2 = this.f18169a;
                    Boxing.boxBoolean(root.post(new Runnable() { // from class: com.aliexpress.aer.core.redirect.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            NetworkRedirectFragment2$listenRedirectState$1.C52401.a.m21407g(networkRedirectFragment2, fragmentActivityM9613p42, interfaceC5242b);
                        }
                    }));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C52401(NetworkRedirectFragment2 networkRedirectFragment2, Continuation<? super C52401> continuation) {
            super(2, continuation);
            this.this$0 = networkRedirectFragment2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C52401(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC18308h1 interfaceC18308h1M21428i0 = this.this$0.m21400V4().m21428i0();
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
            return ((C52401) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkRedirectFragment2$listenRedirectState$1(NetworkRedirectFragment2 networkRedirectFragment2, Continuation<? super NetworkRedirectFragment2$listenRedirectState$1> continuation) {
        super(2, continuation);
        this.this$0 = networkRedirectFragment2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkRedirectFragment2$listenRedirectState$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            NetworkRedirectFragment2 networkRedirectFragment2 = this.this$0;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            C52401 c52401 = new C52401(networkRedirectFragment2, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.m10298b(networkRedirectFragment2, state, c52401, this) == coroutine_suspended) {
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
        return ((NetworkRedirectFragment2$listenRedirectState$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
