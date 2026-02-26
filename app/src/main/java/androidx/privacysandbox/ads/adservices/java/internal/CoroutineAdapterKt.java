package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18468s0;

/* loaded from: classes3.dex */
public abstract class CoroutineAdapterKt {
    /* renamed from: b */
    public static final InterfaceFutureC11769o m11519b(final InterfaceC18468s0 interfaceC18468s0, final Object obj) {
        Intrinsics.checkNotNullParameter(interfaceC18468s0, "<this>");
        InterfaceFutureC11769o interfaceFutureC11769oM5629a = CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.privacysandbox.ads.adservices.java.internal.a
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return CoroutineAdapterKt.m11521d(interfaceC18468s0, obj, c1421a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceFutureC11769oM5629a, "getFuture { completer ->…      }\n        tag\n    }");
        return interfaceFutureC11769oM5629a;
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceFutureC11769o m11520c(InterfaceC18468s0 interfaceC18468s0, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return m11519b(interfaceC18468s0, obj);
    }

    /* renamed from: d */
    public static final Object m11521d(final InterfaceC18468s0 this_asListenableFuture, Object obj, final CallbackToFutureAdapter.C1421a completer) {
        Intrinsics.checkNotNullParameter(this_asListenableFuture, "$this_asListenableFuture");
        Intrinsics.checkNotNullParameter(completer, "completer");
        this_asListenableFuture.mo58278s(new Function1<Throwable, Unit>() { // from class: androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt$asListenableFuture$1$1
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
            public final void invoke2(Throwable th2) {
                if (th2 == null) {
                    completer.m5632c(this_asListenableFuture.mo59217g());
                } else if (th2 instanceof CancellationException) {
                    completer.m5633d();
                } else {
                    completer.m5635f(th2);
                }
            }
        });
        return obj;
    }
}
