package p406m2;

import androidx.collection.C1390g0;
import androidx.core.util.C1612g;
import androidx.core.util.InterfaceC1611f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: m2.a */
/* loaded from: classes.dex */
public final class C19023a {

    /* renamed from: a */
    public final InterfaceC1611f f55422a = new C1612g(10);

    /* renamed from: b */
    public final C1390g0 f55423b = new C1390g0();

    /* renamed from: c */
    public final ArrayList f55424c = new ArrayList();

    /* renamed from: d */
    public final HashSet f55425d = new HashSet();

    /* renamed from: a */
    public void m61003a(Object obj, Object obj2) {
        if (!this.f55423b.containsKey(obj) || !this.f55423b.containsKey(obj2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList arrayListM61008f = (ArrayList) this.f55423b.get(obj);
        if (arrayListM61008f == null) {
            arrayListM61008f = m61008f();
            this.f55423b.put(obj, arrayListM61008f);
        }
        arrayListM61008f.add(obj2);
    }

    /* renamed from: b */
    public void m61004b(Object obj) {
        if (this.f55423b.containsKey(obj)) {
            return;
        }
        this.f55423b.put(obj, null);
    }

    /* renamed from: c */
    public void m61005c() {
        int size = this.f55423b.size();
        for (int i11 = 0; i11 < size; i11++) {
            ArrayList arrayList = (ArrayList) this.f55423b.m5522j(i11);
            if (arrayList != null) {
                m61013k(arrayList);
            }
        }
        this.f55423b.clear();
    }

    /* renamed from: d */
    public boolean m61006d(Object obj) {
        return this.f55423b.containsKey(obj);
    }

    /* renamed from: e */
    public final void m61007e(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f55423b.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                m61007e(arrayList2.get(i11), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* renamed from: f */
    public final ArrayList m61008f() {
        ArrayList arrayList = (ArrayList) this.f55422a.mo7160b();
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* renamed from: g */
    public List m61009g(Object obj) {
        return (List) this.f55423b.get(obj);
    }

    /* renamed from: h */
    public List m61010h(Object obj) {
        int size = this.f55423b.size();
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < size; i11++) {
            ArrayList arrayList2 = (ArrayList) this.f55423b.m5522j(i11);
            if (arrayList2 != null && arrayList2.contains(obj)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f55423b.m5518f(i11));
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public ArrayList m61011i() {
        this.f55424c.clear();
        this.f55425d.clear();
        int size = this.f55423b.size();
        for (int i11 = 0; i11 < size; i11++) {
            m61007e(this.f55423b.m5518f(i11), this.f55424c, this.f55425d);
        }
        return this.f55424c;
    }

    /* renamed from: j */
    public boolean m61012j(Object obj) {
        int size = this.f55423b.size();
        for (int i11 = 0; i11 < size; i11++) {
            ArrayList arrayList = (ArrayList) this.f55423b.m5522j(i11);
            if (arrayList != null && arrayList.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: k */
    public final void m61013k(ArrayList arrayList) {
        arrayList.clear();
        this.f55422a.mo7159a(arrayList);
    }
}
