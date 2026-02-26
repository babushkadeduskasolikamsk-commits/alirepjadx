package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
public final class OnTimeout {

    /* renamed from: a */
    public final long f53708a;

    public OnTimeout(long j11) {
        this.f53708a = j11;
    }

    /* renamed from: e */
    public static final void m59264e(InterfaceC18485j interfaceC18485j, OnTimeout onTimeout) {
        interfaceC18485j.mo59281f(onTimeout, Unit.INSTANCE);
    }

    /* renamed from: c */
    public final InterfaceC18480e m59265c() {
        OnTimeout$selectClause$1 onTimeout$selectClause$1 = OnTimeout$selectClause$1.INSTANCE;
        Intrinsics.checkNotNull(onTimeout$selectClause$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new C18481f(this, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(onTimeout$selectClause$1, 3), null, 4, null);
    }

    /* renamed from: d */
    public final void m59266d(final InterfaceC18485j interfaceC18485j, Object obj) {
        if (this.f53708a <= 0) {
            interfaceC18485j.mo59279d(Unit.INSTANCE);
            return;
        }
        Runnable runnable = new Runnable() { // from class: kotlinx.coroutines.selects.a
            @Override // java.lang.Runnable
            public final void run() {
                OnTimeout.m59264e(interfaceC18485j, this);
            }
        };
        Intrinsics.checkNotNull(interfaceC18485j, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        SelectImplementation selectImplementation = (SelectImplementation) interfaceC18485j;
        CoroutineContext context = selectImplementation.getContext();
        selectImplementation.mo59280e(DelayKt.m58192d(context).mo57682n(this.f53708a, runnable, context));
    }
}
