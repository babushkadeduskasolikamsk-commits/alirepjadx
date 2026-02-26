package p499pv;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p197ev.InterfaceC14302f;

/* renamed from: pv.e */
/* loaded from: classes.dex */
public class C20294e {

    /* renamed from: a */
    public final List f59732a = new ArrayList();

    /* renamed from: b */
    public final Map f59733b = new HashMap();

    /* renamed from: pv.e$a */
    public static class a {

        /* renamed from: a */
        public final Class f59734a;

        /* renamed from: b */
        public final Class f59735b;

        /* renamed from: c */
        public final InterfaceC14302f f59736c;

        public a(Class cls, Class cls2, InterfaceC14302f interfaceC14302f) {
            this.f59734a = cls;
            this.f59735b = cls2;
            this.f59736c = interfaceC14302f;
        }

        /* renamed from: a */
        public boolean m64966a(Class cls, Class cls2) {
            return this.f59734a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f59735b);
        }
    }

    /* renamed from: a */
    public synchronized void m64961a(String str, InterfaceC14302f interfaceC14302f, Class cls, Class cls2) {
        m64963c(str).add(new a(cls, cls2, interfaceC14302f));
    }

    /* renamed from: b */
    public synchronized List m64962b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f59732a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f59733b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.m64966a(cls, cls2)) {
                        arrayList.add(aVar.f59736c);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public final synchronized List m64963c(String str) {
        List arrayList;
        try {
            if (!this.f59732a.contains(str)) {
                this.f59732a.add(str);
            }
            arrayList = (List) this.f59733b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f59733b.put(str, arrayList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    /* renamed from: d */
    public synchronized List m64964d(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f59732a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f59733b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.m64966a(cls, cls2) && !arrayList.contains(aVar.f59735b)) {
                        arrayList.add(aVar.f59735b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public synchronized void m64965e(List list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f59732a);
            this.f59732a.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f59732a.add((String) it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f59732a.add(str);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
