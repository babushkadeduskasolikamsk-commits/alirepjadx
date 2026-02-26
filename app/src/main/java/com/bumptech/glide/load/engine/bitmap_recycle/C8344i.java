package com.bumptech.glide.load.engine.bitmap_recycle;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.i */
/* loaded from: classes.dex */
public final class C8344i implements InterfaceC8337b {

    /* renamed from: a */
    public final C8342g f25710a = new C8342g();

    /* renamed from: b */
    public final b f25711b = new b();

    /* renamed from: c */
    public final Map f25712c = new HashMap();

    /* renamed from: d */
    public final Map f25713d = new HashMap();

    /* renamed from: e */
    public final int f25714e;

    /* renamed from: f */
    public int f25715f;

    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.i$a */
    public static final class a implements InterfaceC8347l {

        /* renamed from: a */
        public final b f25716a;

        /* renamed from: b */
        public int f25717b;

        /* renamed from: c */
        public Class f25718c;

        public a(b bVar) {
            this.f25716a = bVar;
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8347l
        /* renamed from: a */
        public void mo31483a() {
            this.f25716a.m31453c(this);
        }

        /* renamed from: b */
        public void m31484b(int i11, Class cls) {
            this.f25717b = i11;
            this.f25718c = cls;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f25717b == aVar.f25717b && this.f25718c == aVar.f25718c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i11 = this.f25717b * 31;
            Class cls = this.f25718c;
            return i11 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f25717b + "array=" + this.f25718c + '}';
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.i$b */
    public static final class b extends AbstractC8338c {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.AbstractC8338c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo31451a() {
            return new a(this);
        }

        /* renamed from: e */
        public a m31486e(int i11, Class cls) {
            a aVar = (a) m31452b();
            aVar.m31484b(i11, cls);
            return aVar;
        }
    }

    public C8344i(int i11) {
        this.f25714e = i11;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b
    /* renamed from: a */
    public synchronized void mo31448a(int i11) {
        try {
            if (i11 >= 40) {
                clearMemory();
            } else if (i11 >= 20 || i11 == 15) {
                m31474f(this.f25714e / 2);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b
    /* renamed from: b */
    public synchronized Object mo31449b(int i11, Class cls) {
        Integer num;
        try {
            num = (Integer) m31479k(cls).ceilingKey(Integer.valueOf(i11));
        } catch (Throwable th2) {
            throw th2;
        }
        return m31478j(m31482n(i11, num) ? this.f25711b.m31486e(num.intValue(), cls) : this.f25711b.m31486e(i11, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b
    /* renamed from: c */
    public synchronized Object mo31450c(int i11, Class cls) {
        return m31478j(this.f25711b.m31486e(i11, cls), cls);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b
    public synchronized void clearMemory() {
        m31474f(0);
    }

    /* renamed from: d */
    public final void m31472d(int i11, Class cls) {
        NavigableMap navigableMapM31479k = m31479k(cls);
        Integer num = (Integer) navigableMapM31479k.get(Integer.valueOf(i11));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM31479k.remove(Integer.valueOf(i11));
                return;
            } else {
                navigableMapM31479k.put(Integer.valueOf(i11), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i11 + ", this: " + this);
    }

    /* renamed from: e */
    public final void m31473e() {
        m31474f(this.f25714e);
    }

    /* renamed from: f */
    public final void m31474f(int i11) {
        while (this.f25715f > i11) {
            Object objM31466f = this.f25710a.m31466f();
            AbstractC21945k.m70053d(objM31466f);
            InterfaceC8336a interfaceC8336aM31475g = m31475g(objM31466f);
            this.f25715f -= interfaceC8336aM31475g.mo31447c(objM31466f) * interfaceC8336aM31475g.mo31446b();
            m31472d(interfaceC8336aM31475g.mo31447c(objM31466f), objM31466f.getClass());
            if (Log.isLoggable(interfaceC8336aM31475g.mo31445a(), 2)) {
                interfaceC8336aM31475g.mo31445a();
                interfaceC8336aM31475g.mo31447c(objM31466f);
            }
        }
    }

    /* renamed from: g */
    public final InterfaceC8336a m31475g(Object obj) {
        return m31476h(obj.getClass());
    }

    /* renamed from: h */
    public final InterfaceC8336a m31476h(Class cls) {
        InterfaceC8336a c8341f;
        InterfaceC8336a interfaceC8336a = (InterfaceC8336a) this.f25713d.get(cls);
        if (interfaceC8336a != null) {
            return interfaceC8336a;
        }
        if (cls.equals(int[].class)) {
            c8341f = new C8343h();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
            }
            c8341f = new C8341f();
        }
        this.f25713d.put(cls, c8341f);
        return c8341f;
    }

    /* renamed from: i */
    public final Object m31477i(a aVar) {
        return this.f25710a.m31462a(aVar);
    }

    /* renamed from: j */
    public final Object m31478j(a aVar, Class cls) {
        InterfaceC8336a interfaceC8336aM31476h = m31476h(cls);
        Object objM31477i = m31477i(aVar);
        if (objM31477i != null) {
            this.f25715f -= interfaceC8336aM31476h.mo31447c(objM31477i) * interfaceC8336aM31476h.mo31446b();
            m31472d(interfaceC8336aM31476h.mo31447c(objM31477i), cls);
        }
        if (objM31477i != null) {
            return objM31477i;
        }
        if (Log.isLoggable(interfaceC8336aM31476h.mo31445a(), 2)) {
            interfaceC8336aM31476h.mo31445a();
            int i11 = aVar.f25717b;
        }
        return interfaceC8336aM31476h.newArray(aVar.f25717b);
    }

    /* renamed from: k */
    public final NavigableMap m31479k(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f25712c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f25712c.put(cls, treeMap);
        return treeMap;
    }

    /* renamed from: l */
    public final boolean m31480l() {
        int i11 = this.f25715f;
        return i11 == 0 || this.f25714e / i11 >= 2;
    }

    /* renamed from: m */
    public final boolean m31481m(int i11) {
        return i11 <= this.f25714e / 2;
    }

    /* renamed from: n */
    public final boolean m31482n(int i11, Integer num) {
        if (num != null) {
            return m31480l() || num.intValue() <= i11 * 8;
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b
    public synchronized void put(Object obj) {
        Class<?> cls = obj.getClass();
        InterfaceC8336a interfaceC8336aM31476h = m31476h(cls);
        int iMo31447c = interfaceC8336aM31476h.mo31447c(obj);
        int iMo31446b = interfaceC8336aM31476h.mo31446b() * iMo31447c;
        if (m31481m(iMo31446b)) {
            a aVarM31486e = this.f25711b.m31486e(iMo31447c, cls);
            this.f25710a.m31465d(aVarM31486e, obj);
            NavigableMap navigableMapM31479k = m31479k(cls);
            Integer num = (Integer) navigableMapM31479k.get(Integer.valueOf(aVarM31486e.f25717b));
            Integer numValueOf = Integer.valueOf(aVarM31486e.f25717b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM31479k.put(numValueOf, Integer.valueOf(iIntValue));
            this.f25715f += iMo31446b;
            m31473e();
        }
    }
}
