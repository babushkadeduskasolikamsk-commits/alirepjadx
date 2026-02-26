package coil.request;

import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2176u;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;

/* renamed from: coil.request.f */
/* loaded from: classes3.dex */
public final class C3794f extends Lifecycle {

    /* renamed from: b */
    public static final C3794f f12969b = new C3794f();

    /* renamed from: c */
    public static final InterfaceC2178v f12970c = new InterfaceC2178v() { // from class: coil.request.e
        @Override // androidx.view.InterfaceC2178v
        /* renamed from: U1 */
        public final Lifecycle mo1133U1() {
            return C3794f.m16387f();
        }
    };

    /* renamed from: f */
    public static final Lifecycle m16387f() {
        return f12969b;
    }

    @Override // androidx.view.Lifecycle
    /* renamed from: a */
    public void mo10257a(InterfaceC2176u interfaceC2176u) {
        if (!(interfaceC2176u instanceof InterfaceC2152i)) {
            throw new IllegalArgumentException((interfaceC2176u + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        InterfaceC2152i interfaceC2152i = (InterfaceC2152i) interfaceC2176u;
        InterfaceC2178v interfaceC2178v = f12970c;
        interfaceC2152i.mo9208b(interfaceC2178v);
        interfaceC2152i.onStart(interfaceC2178v);
        interfaceC2152i.onResume(interfaceC2178v);
    }

    @Override // androidx.view.Lifecycle
    /* renamed from: b */
    public Lifecycle.State mo10258b() {
        return Lifecycle.State.RESUMED;
    }

    @Override // androidx.view.Lifecycle
    /* renamed from: d */
    public void mo10260d(InterfaceC2176u interfaceC2176u) {
    }

    public String toString() {
        return "coil.request.GlobalLifecycle";
    }
}
