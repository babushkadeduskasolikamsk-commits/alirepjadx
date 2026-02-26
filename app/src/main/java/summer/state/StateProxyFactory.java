package summer.state;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import summer.InterfaceC21611e;
import summer.state.StateProxy;

/* loaded from: classes6.dex */
public interface StateProxyFactory extends InterfaceC21611e {

    public static final class DefaultImpls {
        /* renamed from: a */
        public static StateProxy.C21635a m69366a(final StateProxyFactory stateProxyFactory, Function1 function1, Object obj, InterfaceC21637b strategy, Object obj2, InterfaceC21636a interfaceC21636a) {
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            return new StateProxy.C21635a(function1, obj, stateProxyFactory.mo69296G(), obj2, interfaceC21636a, strategy, new Function1<StateProxy, Unit>() { // from class: summer.state.StateProxyFactory$state$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(StateProxy stateProxy) {
                    invoke2(stateProxy);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull StateProxy proxy) {
                    Intrinsics.checkNotNullParameter(proxy, "proxy");
                    stateProxyFactory.mo69310t(proxy);
                }
            });
        }

        /* renamed from: b */
        public static /* synthetic */ StateProxy.C21635a m69367b(StateProxyFactory stateProxyFactory, Function1 function1, Object obj, InterfaceC21637b interfaceC21637b, Object obj2, InterfaceC21636a interfaceC21636a, int i11, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: state");
            }
            if ((i11 & 1) != 0) {
                function1 = null;
            }
            if ((i11 & 16) != 0) {
                interfaceC21636a = null;
            }
            return stateProxyFactory.mo69295E(function1, obj, interfaceC21637b, obj2, interfaceC21636a);
        }
    }

    /* renamed from: E */
    StateProxy.C21635a mo69295E(Function1 function1, Object obj, InterfaceC21637b interfaceC21637b, Object obj2, InterfaceC21636a interfaceC21636a);

    /* renamed from: t */
    void mo69310t(StateProxy stateProxy);
}
