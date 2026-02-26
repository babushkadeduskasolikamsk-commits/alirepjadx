package p611t0;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: t0.b */
/* loaded from: classes.dex */
public class C21657b implements Iterable {

    /* renamed from: a */
    public c f64030a;

    /* renamed from: b */
    public c f64031b;

    /* renamed from: c */
    public WeakHashMap f64032c = new WeakHashMap();

    /* renamed from: d */
    public int f64033d = 0;

    /* renamed from: t0.b$a */
    public static class a extends e {
        public a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // p611t0.C21657b.e
        /* renamed from: b */
        public c mo69407b(c cVar) {
            return cVar.f64037d;
        }

        @Override // p611t0.C21657b.e
        /* renamed from: c */
        public c mo69408c(c cVar) {
            return cVar.f64036c;
        }
    }

    /* renamed from: t0.b$b */
    public static class b extends e {
        public b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // p611t0.C21657b.e
        /* renamed from: b */
        public c mo69407b(c cVar) {
            return cVar.f64036c;
        }

        @Override // p611t0.C21657b.e
        /* renamed from: c */
        public c mo69408c(c cVar) {
            return cVar.f64037d;
        }
    }

    /* renamed from: t0.b$c */
    public static class c implements Map.Entry {

        /* renamed from: a */
        public final Object f64034a;

        /* renamed from: b */
        public final Object f64035b;

        /* renamed from: c */
        public c f64036c;

        /* renamed from: d */
        public c f64037d;

        public c(Object obj, Object obj2) {
            this.f64034a = obj;
            this.f64035b = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f64034a.equals(cVar.f64034a) && this.f64035b.equals(cVar.f64035b);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f64034a;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f64035b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f64034a.hashCode() ^ this.f64035b.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f64034a + "=" + this.f64035b;
        }
    }

    /* renamed from: t0.b$d */
    public class d implements Iterator, f {

        /* renamed from: a */
        public c f64038a;

        /* renamed from: b */
        public boolean f64039b = true;

        public d() {
        }

        @Override // p611t0.C21657b.f
        /* renamed from: a */
        public void mo69409a(c cVar) {
            c cVar2 = this.f64038a;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f64037d;
                this.f64038a = cVar3;
                this.f64039b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f64039b) {
                this.f64039b = false;
                this.f64038a = C21657b.this.f64030a;
            } else {
                c cVar = this.f64038a;
                this.f64038a = cVar != null ? cVar.f64036c : null;
            }
            return this.f64038a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f64039b) {
                return C21657b.this.f64030a != null;
            }
            c cVar = this.f64038a;
            return (cVar == null || cVar.f64036c == null) ? false : true;
        }
    }

    /* renamed from: t0.b$e */
    public static abstract class e implements Iterator, f {

        /* renamed from: a */
        public c f64041a;

        /* renamed from: b */
        public c f64042b;

        public e(c cVar, c cVar2) {
            this.f64041a = cVar2;
            this.f64042b = cVar;
        }

        @Override // p611t0.C21657b.f
        /* renamed from: a */
        public void mo69409a(c cVar) {
            if (this.f64041a == cVar && cVar == this.f64042b) {
                this.f64042b = null;
                this.f64041a = null;
            }
            c cVar2 = this.f64041a;
            if (cVar2 == cVar) {
                this.f64041a = mo69407b(cVar2);
            }
            if (this.f64042b == cVar) {
                this.f64042b = m69412e();
            }
        }

        /* renamed from: b */
        public abstract c mo69407b(c cVar);

        /* renamed from: c */
        public abstract c mo69408c(c cVar);

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f64042b;
            this.f64042b = m69412e();
            return cVar;
        }

        /* renamed from: e */
        public final c m69412e() {
            c cVar = this.f64042b;
            c cVar2 = this.f64041a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return mo69408c(cVar);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f64042b != null;
        }
    }

    /* renamed from: t0.b$f */
    public interface f {
        /* renamed from: a */
        void mo69409a(c cVar);
    }

    /* renamed from: b */
    public Map.Entry m69403b() {
        return this.f64030a;
    }

    /* renamed from: d */
    public c mo69399d(Object obj) {
        c cVar = this.f64030a;
        while (cVar != null && !cVar.f64034a.equals(obj)) {
            cVar = cVar.f64036c;
        }
        return cVar;
    }

    public Iterator descendingIterator() {
        b bVar = new b(this.f64031b, this.f64030a);
        this.f64032c.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C21657b)) {
            return false;
        }
        C21657b c21657b = (C21657b) obj;
        if (size() != c21657b.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = c21657b.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    /* renamed from: f */
    public d m69404f() {
        d dVar = new d();
        this.f64032c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    /* renamed from: i */
    public Map.Entry m69405i() {
        return this.f64031b;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f64030a, this.f64031b);
        this.f64032c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    /* renamed from: k */
    public c m69406k(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f64033d++;
        c cVar2 = this.f64031b;
        if (cVar2 == null) {
            this.f64030a = cVar;
            this.f64031b = cVar;
            return cVar;
        }
        cVar2.f64036c = cVar;
        cVar.f64037d = cVar2;
        this.f64031b = cVar;
        return cVar;
    }

    /* renamed from: l */
    public Object mo69400l(Object obj, Object obj2) {
        c cVarMo69399d = mo69399d(obj);
        if (cVarMo69399d != null) {
            return cVarMo69399d.f64035b;
        }
        m69406k(obj, obj2);
        return null;
    }

    /* renamed from: o */
    public Object mo69401o(Object obj) {
        c cVarMo69399d = mo69399d(obj);
        if (cVarMo69399d == null) {
            return null;
        }
        this.f64033d--;
        if (!this.f64032c.isEmpty()) {
            Iterator it = this.f64032c.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).mo69409a(cVarMo69399d);
            }
        }
        c cVar = cVarMo69399d.f64037d;
        if (cVar != null) {
            cVar.f64036c = cVarMo69399d.f64036c;
        } else {
            this.f64030a = cVarMo69399d.f64036c;
        }
        c cVar2 = cVarMo69399d.f64036c;
        if (cVar2 != null) {
            cVar2.f64037d = cVar;
        } else {
            this.f64031b = cVar;
        }
        cVarMo69399d.f64036c = null;
        cVarMo69399d.f64037d = null;
        return cVarMo69399d.f64035b;
    }

    public int size() {
        return this.f64033d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb2.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
