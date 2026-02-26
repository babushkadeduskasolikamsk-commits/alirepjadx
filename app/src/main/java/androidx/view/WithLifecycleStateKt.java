package androidx.view;

import androidx.view.Lifecycle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public abstract class WithLifecycleStateKt {

    /* renamed from: androidx.lifecycle.WithLifecycleStateKt$a */
    public static final class RunnableC2133a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Lifecycle f7782a;

        /* renamed from: b */
        public final /* synthetic */ C2135xfdb59cc4 f7783b;

        public RunnableC2133a(Lifecycle lifecycle, C2135xfdb59cc4 c2135xfdb59cc4) {
            this.f7782a = lifecycle;
            this.f7783b = c2135xfdb59cc4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f7782a.mo10257a(this.f7783b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1, androidx.lifecycle.u] */
    /* renamed from: a */
    public static final Object m10313a(final Lifecycle lifecycle, final Lifecycle.State state, boolean z11, final AbstractC18385i0 abstractC18385i0, final Function0 function0, Continuation continuation) {
        final C18451o c18451o = new C18451o(IntrinsicsKt.intercepted(continuation), 1);
        c18451o.m59156I();
        final ?? r12 = new InterfaceC2172s() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public void mo1155g(InterfaceC2178v source, Lifecycle.Event event) {
                Object objM74317constructorimpl;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event != Lifecycle.Event.INSTANCE.m10264d(state)) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        lifecycle.mo10260d(this);
                        InterfaceC18443m interfaceC18443m = c18451o;
                        Result.Companion companion = Result.INSTANCE;
                        interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(new LifecycleDestroyedException())));
                        return;
                    }
                    return;
                }
                lifecycle.mo10260d(this);
                InterfaceC18443m interfaceC18443m2 = c18451o;
                Function0 function02 = function0;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(function02.invoke());
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
                }
                interfaceC18443m2.resumeWith(objM74317constructorimpl);
            }
        };
        if (z11) {
            abstractC18385i0.mo10332i0(EmptyCoroutineContext.INSTANCE, new RunnableC2133a(lifecycle, r12));
        } else {
            lifecycle.mo10257a(r12);
        }
        c18451o.mo59129l(new Function1<Throwable, Unit>() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2

            /* renamed from: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2$a */
            public static final class RunnableC2134a implements Runnable {

                /* renamed from: a */
                public final /* synthetic */ Lifecycle f7784a;

                /* renamed from: b */
                public final /* synthetic */ C2135xfdb59cc4 f7785b;

                public RunnableC2134a(Lifecycle lifecycle, C2135xfdb59cc4 c2135xfdb59cc4) {
                    this.f7784a = lifecycle;
                    this.f7785b = c2135xfdb59cc4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f7784a.mo10260d(this.f7785b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                invoke2(th2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Throwable th2) {
                AbstractC18385i0 abstractC18385i02 = abstractC18385i0;
                EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                if (abstractC18385i02.mo10333r0(emptyCoroutineContext)) {
                    abstractC18385i0.mo10332i0(emptyCoroutineContext, new RunnableC2134a(lifecycle, r12));
                } else {
                    lifecycle.mo10260d(r12);
                }
            }
        });
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objM59153B;
    }
}
