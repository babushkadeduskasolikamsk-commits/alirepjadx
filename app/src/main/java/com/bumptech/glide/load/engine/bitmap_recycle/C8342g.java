package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.g */
/* loaded from: classes.dex */
public class C8342g {

    /* renamed from: a */
    public final a f25704a = new a();

    /* renamed from: b */
    public final Map f25705b = new HashMap();

    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.g$a */
    public static class a {

        /* renamed from: a */
        public final Object f25706a;

        /* renamed from: b */
        public List f25707b;

        /* renamed from: c */
        public a f25708c;

        /* renamed from: d */
        public a f25709d;

        public a() {
            this(null);
        }

        /* renamed from: a */
        public void m31467a(Object obj) {
            if (this.f25707b == null) {
                this.f25707b = new ArrayList();
            }
            this.f25707b.add(obj);
        }

        /* renamed from: b */
        public Object m31468b() {
            int iM31469c = m31469c();
            if (iM31469c > 0) {
                return this.f25707b.remove(iM31469c - 1);
            }
            return null;
        }

        /* renamed from: c */
        public int m31469c() {
            List list = this.f25707b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public a(Object obj) {
            this.f25709d = this;
            this.f25708c = this;
            this.f25706a = obj;
        }
    }

    /* renamed from: e */
    public static void m31460e(a aVar) {
        a aVar2 = aVar.f25709d;
        aVar2.f25708c = aVar.f25708c;
        aVar.f25708c.f25709d = aVar2;
    }

    /* renamed from: g */
    public static void m31461g(a aVar) {
        aVar.f25708c.f25709d = aVar;
        aVar.f25709d.f25708c = aVar;
    }

    /* renamed from: a */
    public Object m31462a(InterfaceC8347l interfaceC8347l) {
        a aVar = (a) this.f25705b.get(interfaceC8347l);
        if (aVar == null) {
            aVar = new a(interfaceC8347l);
            this.f25705b.put(interfaceC8347l, aVar);
        } else {
            interfaceC8347l.mo31483a();
        }
        m31463b(aVar);
        return aVar.m31468b();
    }

    /* renamed from: b */
    public final void m31463b(a aVar) {
        m31460e(aVar);
        a aVar2 = this.f25704a;
        aVar.f25709d = aVar2;
        aVar.f25708c = aVar2.f25708c;
        m31461g(aVar);
    }

    /* renamed from: c */
    public final void m31464c(a aVar) {
        m31460e(aVar);
        a aVar2 = this.f25704a;
        aVar.f25709d = aVar2.f25709d;
        aVar.f25708c = aVar2;
        m31461g(aVar);
    }

    /* renamed from: d */
    public void m31465d(InterfaceC8347l interfaceC8347l, Object obj) {
        a aVar = (a) this.f25705b.get(interfaceC8347l);
        if (aVar == null) {
            aVar = new a(interfaceC8347l);
            m31464c(aVar);
            this.f25705b.put(interfaceC8347l, aVar);
        } else {
            interfaceC8347l.mo31483a();
        }
        aVar.m31467a(obj);
    }

    /* renamed from: f */
    public Object m31466f() {
        for (a aVar = this.f25704a.f25709d; !aVar.equals(this.f25704a); aVar = aVar.f25709d) {
            Object objM31468b = aVar.m31468b();
            if (objM31468b != null) {
                return objM31468b;
            }
            m31460e(aVar);
            this.f25705b.remove(aVar.f25706a);
            ((InterfaceC8347l) aVar.f25706a).mo31483a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f25704a.f25708c;
        boolean z11 = false;
        while (!aVar.equals(this.f25704a)) {
            sb2.append('{');
            sb2.append(aVar.f25706a);
            sb2.append(':');
            sb2.append(aVar.m31469c());
            sb2.append("}, ");
            aVar = aVar.f25708c;
            z11 = true;
        }
        if (z11) {
            sb2.delete(sb2.length() - 2, sb2.length());
        }
        sb2.append(" )");
        return sb2.toString();
    }
}
