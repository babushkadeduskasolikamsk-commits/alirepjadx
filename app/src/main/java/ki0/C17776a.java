package ki0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import summer.InterfaceC21634i;
import summer.state.C21638c;
import summer.state.InterfaceC21637b;
import summer.state.StateProxy;
import summer.state.StateProxyFactory;

/* renamed from: ki0.a */
/* loaded from: classes6.dex */
public final class C17776a implements InterfaceC21637b {

    /* renamed from: a */
    public Object f52775a;

    /* renamed from: b */
    public boolean f52776b;

    /* renamed from: ki0.a$a */
    public interface a extends StateProxyFactory {

        /* renamed from: ki0.a$a$a, reason: collision with other inner class name */
        public static final class C23765a {
            /* renamed from: a */
            public static StateProxy.C21635a m57934a(a aVar, Function1 function1, Object obj) {
                return StateProxyFactory.DefaultImpls.m69367b(aVar, function1, obj, new C17776a(), null, null, 16, null);
            }
        }
    }

    @Override // summer.state.InterfaceC21637b
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object mo57930c(Object obj, C21638c viewPropertySetter, KProperty proxyProperty, Void r42, InterfaceC21634i viewStateProvider) {
        Intrinsics.checkNotNullParameter(viewPropertySetter, "viewPropertySetter");
        Intrinsics.checkNotNullParameter(proxyProperty, "proxyProperty");
        Intrinsics.checkNotNullParameter(viewStateProvider, "viewStateProvider");
        return this.f52776b ? this.f52775a : obj;
    }

    @Override // summer.state.InterfaceC21637b
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void mo57929b(Object obj, Object obj2, C21638c viewPropertySetter, KProperty proxyProperty, Void r52, InterfaceC21634i viewStateProvider) {
        Intrinsics.checkNotNullParameter(viewPropertySetter, "viewPropertySetter");
        Intrinsics.checkNotNullParameter(proxyProperty, "proxyProperty");
        Intrinsics.checkNotNullParameter(viewStateProvider, "viewStateProvider");
        this.f52776b = true;
        this.f52775a = obj;
        Object objInvoke = viewStateProvider.mo69293A().invoke();
        if (objInvoke != null) {
            viewPropertySetter.m69368a(obj, objInvoke);
        }
    }

    @Override // summer.state.InterfaceC21637b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo57928a(Object obj, C21638c viewPropertySetter, KProperty proxyProperty, Void r42, InterfaceC21634i viewStateProvider) {
        Intrinsics.checkNotNullParameter(viewPropertySetter, "viewPropertySetter");
        Intrinsics.checkNotNullParameter(proxyProperty, "proxyProperty");
        Intrinsics.checkNotNullParameter(viewStateProvider, "viewStateProvider");
        Object objInvoke = viewStateProvider.mo69293A().invoke();
        if (objInvoke != null) {
            if (this.f52776b) {
                viewPropertySetter.m69368a(this.f52775a, objInvoke);
            } else {
                viewPropertySetter.m69368a(obj, objInvoke);
            }
        }
    }
}
