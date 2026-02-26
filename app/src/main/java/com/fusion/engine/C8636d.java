package com.fusion.engine;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.d */
/* loaded from: classes.dex */
public final class C8636d {

    /* renamed from: a */
    public static final C8636d f26790a = new C8636d();

    /* renamed from: b */
    public static final HashMap f26791b = new HashMap();

    /* renamed from: c */
    public static final HashMap f26792c = new HashMap();

    /* renamed from: d */
    public static final List f26793d = new ArrayList();

    /* renamed from: com.fusion.engine.d$a */
    public static class a implements InterfaceC8639g {

        /* renamed from: a */
        public final WeakReference f26794a;

        public a(InterfaceC8639g observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.f26794a = new WeakReference(observer);
        }

        @Override // com.fusion.engine.InterfaceC8639g
        /* renamed from: z */
        public boolean mo32558z(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            InterfaceC8639g interfaceC8639g = (InterfaceC8639g) this.f26794a.get();
            if (interfaceC8639g == null) {
                return false;
            }
            return interfaceC8639g.mo32558z(name);
        }
    }

    /* renamed from: a */
    public final void m32737a(InterfaceC8639g observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        List list = f26793d;
        synchronized (list) {
            list.add(observer);
        }
    }

    /* renamed from: b */
    public final void m32738b(InterfaceC8639g observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        m32737a(new a(observer));
    }

    /* renamed from: c */
    public final void m32739c(InterfaceC8639g observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        List list = f26793d;
        synchronized (list) {
            list.remove(observer);
        }
    }
}
