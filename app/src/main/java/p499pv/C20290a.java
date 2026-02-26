package p499pv;

import java.util.ArrayList;
import java.util.List;
import p197ev.InterfaceC14297a;

/* renamed from: pv.a */
/* loaded from: classes.dex */
public class C20290a {

    /* renamed from: a */
    public final List f59723a = new ArrayList();

    /* renamed from: pv.a$a */
    public static final class a {

        /* renamed from: a */
        public final Class f59724a;

        /* renamed from: b */
        public final InterfaceC14297a f59725b;

        public a(Class cls, InterfaceC14297a interfaceC14297a) {
            this.f59724a = cls;
            this.f59725b = interfaceC14297a;
        }

        /* renamed from: a */
        public boolean m64952a(Class cls) {
            return this.f59724a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized void m64950a(Class cls, InterfaceC14297a interfaceC14297a) {
        this.f59723a.add(new a(cls, interfaceC14297a));
    }

    /* renamed from: b */
    public synchronized InterfaceC14297a m64951b(Class cls) {
        for (a aVar : this.f59723a) {
            if (aVar.m64952a(cls)) {
                return aVar.f59725b;
            }
        }
        return null;
    }
}
