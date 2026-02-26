package p499pv;

import java.util.ArrayList;
import java.util.List;
import p197ev.InterfaceC14303g;

/* renamed from: pv.f */
/* loaded from: classes.dex */
public class C20295f {

    /* renamed from: a */
    public final List f59737a = new ArrayList();

    /* renamed from: pv.f$a */
    public static final class a {

        /* renamed from: a */
        public final Class f59738a;

        /* renamed from: b */
        public final InterfaceC14303g f59739b;

        public a(Class cls, InterfaceC14303g interfaceC14303g) {
            this.f59738a = cls;
            this.f59739b = interfaceC14303g;
        }

        /* renamed from: a */
        public boolean m64969a(Class cls) {
            return this.f59738a.isAssignableFrom(cls);
        }
    }

    /* renamed from: a */
    public synchronized void m64967a(Class cls, InterfaceC14303g interfaceC14303g) {
        this.f59737a.add(new a(cls, interfaceC14303g));
    }

    /* renamed from: b */
    public synchronized InterfaceC14303g m64968b(Class cls) {
        int size = this.f59737a.size();
        for (int i11 = 0; i11 < size; i11++) {
            a aVar = (a) this.f59737a.get(i11);
            if (aVar.m64969a(cls)) {
                return aVar.f59739b;
            }
        }
        return null;
    }
}
