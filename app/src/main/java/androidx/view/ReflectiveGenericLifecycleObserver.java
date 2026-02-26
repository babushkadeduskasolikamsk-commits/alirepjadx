package androidx.view;

import androidx.view.C2142d;
import androidx.view.Lifecycle;
import java.lang.reflect.InvocationTargetException;

@Deprecated
/* loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements InterfaceC2172s {

    /* renamed from: a */
    public final Object f7757a;

    /* renamed from: b */
    public final C2142d.a f7758b;

    public ReflectiveGenericLifecycleObserver(Object obj) {
        this.f7757a = obj;
        this.f7758b = C2142d.f7799c.m10326c(obj.getClass());
    }

    @Override // androidx.view.InterfaceC2172s
    /* renamed from: g */
    public void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f7758b.m10330a(interfaceC2178v, event, this.f7757a);
    }
}
