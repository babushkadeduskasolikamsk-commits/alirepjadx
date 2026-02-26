package sg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p518qg.InterfaceC20473a;

/* renamed from: sg.g */
/* loaded from: classes.dex */
public final class C21540g {

    /* renamed from: a */
    public static final C21540g f63831a = new C21540g();

    /* renamed from: b */
    public static final Set f63832b = new LinkedHashSet();

    /* renamed from: c */
    public static final List f63833c = new ArrayList();

    /* renamed from: d */
    public static final List f63834d = new ArrayList();

    /* renamed from: e */
    public static InterfaceC20473a f63835e;

    /* renamed from: d */
    public static final void m69140d(InterfaceC20473a coordinator) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        f63833c.add(coordinator);
        Iterator it = f63832b.iterator();
        while (it.hasNext()) {
            ((InterfaceC21539f) it.next()).mo29383a(coordinator);
        }
    }

    /* renamed from: e */
    public static final void m69141e(InterfaceC21534a interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        f63834d.add(interceptor);
        Iterator it = f63832b.iterator();
        while (it.hasNext()) {
            ((InterfaceC21539f) it.next()).mo29385c(interceptor);
        }
    }

    /* renamed from: f */
    public static final void m69142f(InterfaceC21539f listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        f63832b.add(listener);
    }

    /* renamed from: g */
    public static final void m69143g(InterfaceC20473a interfaceC20473a) {
        InterfaceC20473a interfaceC20473a2 = f63835e;
        f63835e = interfaceC20473a;
        if (interfaceC20473a2 != null) {
            Iterator it = f63832b.iterator();
            while (it.hasNext()) {
                ((InterfaceC21539f) it.next()).mo29386d(interfaceC20473a2);
            }
        }
        if (interfaceC20473a != null) {
            Iterator it2 = f63832b.iterator();
            while (it2.hasNext()) {
                ((InterfaceC21539f) it2.next()).mo29383a(interfaceC20473a);
            }
        }
    }

    /* renamed from: h */
    public static final void m69144h(InterfaceC21534a interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        f63834d.remove(interceptor);
        Iterator it = f63832b.iterator();
        while (it.hasNext()) {
            ((InterfaceC21539f) it.next()).mo29384b(interceptor);
        }
    }

    /* renamed from: a */
    public final List m69145a() {
        return f63833c;
    }

    /* renamed from: b */
    public final InterfaceC20473a m69146b() {
        return f63835e;
    }

    /* renamed from: c */
    public final List m69147c() {
        return f63834d;
    }
}
