package p439nv;

import java.util.ArrayList;
import java.util.List;

/* renamed from: nv.f */
/* loaded from: classes.dex */
public class C19520f {

    /* renamed from: a */
    public final List f57366a = new ArrayList();

    /* renamed from: nv.f$a */
    public static final class a {

        /* renamed from: a */
        public final Class f57367a;

        /* renamed from: b */
        public final Class f57368b;

        /* renamed from: c */
        public final InterfaceC19519e f57369c;

        public a(Class cls, Class cls2, InterfaceC19519e interfaceC19519e) {
            this.f57367a = cls;
            this.f57368b = cls2;
            this.f57369c = interfaceC19519e;
        }

        /* renamed from: a */
        public boolean m62538a(Class cls, Class cls2) {
            return this.f57367a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f57368b);
        }
    }

    /* renamed from: a */
    public synchronized InterfaceC19519e m62535a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C19521g.m62539b();
        }
        for (a aVar : this.f57366a) {
            if (aVar.m62538a(cls, cls2)) {
                return aVar.f57369c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* renamed from: b */
    public synchronized List m62536b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f57366a) {
            if (aVar.m62538a(cls, cls2) && !arrayList.contains(aVar.f57368b)) {
                arrayList.add(aVar.f57368b);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public synchronized void m62537c(Class cls, Class cls2, InterfaceC19519e interfaceC19519e) {
        this.f57366a.add(new a(cls, cls2, interfaceC19519e));
    }
}
