package com.google.crypto.tink;

import com.google.crypto.tink.proto.C11817a;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;
import e30.C14132h;
import e30.C14136l;
import h30.C15029a;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import k30.AbstractC17665k;
import p315j$.util.concurrent.ConcurrentHashMap;
import x20.AbstractC22880c;
import x20.AbstractC22882e;
import x20.AbstractC22883f;
import x20.AbstractC22894q;

/* renamed from: com.google.crypto.tink.c */
/* loaded from: classes.dex */
public final class C11781c {

    /* renamed from: a */
    public final ConcurrentMap f35766a;

    /* renamed from: b */
    public c f35767b;

    /* renamed from: c */
    public final Class f35768c;

    /* renamed from: d */
    public final C15029a f35769d;

    /* renamed from: e */
    public final boolean f35770e;

    /* renamed from: com.google.crypto.tink.c$b */
    public static class b {

        /* renamed from: a */
        public final Class f35771a;

        /* renamed from: b */
        public ConcurrentMap f35772b;

        /* renamed from: c */
        public c f35773c;

        /* renamed from: d */
        public C15029a f35774d;

        /* renamed from: a */
        public b m41968a(Object obj, C11817a.c cVar) {
            return m41970c(obj, cVar, true);
        }

        /* renamed from: b */
        public b m41969b(Object obj, C11817a.c cVar) {
            return m41970c(obj, cVar, false);
        }

        /* renamed from: c */
        public final b m41970c(Object obj, C11817a.c cVar, boolean z11) throws GeneralSecurityException {
            if (this.f35772b == null) {
                throw new IllegalStateException("addPrimitive cannot be called after build");
            }
            if (cVar.m42043P() != KeyStatusType.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            c cVarM41959b = C11781c.m41959b(obj, cVar, this.f35772b);
            if (!z11) {
                return this;
            }
            if (this.f35773c != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.f35773c = cVarM41959b;
            return this;
        }

        /* renamed from: d */
        public C11781c m41971d() {
            ConcurrentMap concurrentMap = this.f35772b;
            if (concurrentMap == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            C11781c c11781c = new C11781c(concurrentMap, this.f35773c, this.f35774d, this.f35771a);
            this.f35772b = null;
            return c11781c;
        }

        /* renamed from: e */
        public b m41972e(C15029a c15029a) {
            if (this.f35772b == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.f35774d = c15029a;
            return this;
        }

        public b(Class cls) {
            this.f35772b = new ConcurrentHashMap();
            this.f35771a = cls;
            this.f35774d = C15029a.f44447b;
        }
    }

    /* renamed from: com.google.crypto.tink.c$c */
    public static final class c {

        /* renamed from: a */
        public final Object f35775a;

        /* renamed from: b */
        public final byte[] f35776b;

        /* renamed from: c */
        public final KeyStatusType f35777c;

        /* renamed from: d */
        public final OutputPrefixType f35778d;

        /* renamed from: e */
        public final int f35779e;

        /* renamed from: f */
        public final AbstractC22883f f35780f;

        public c(Object obj, byte[] bArr, KeyStatusType keyStatusType, OutputPrefixType outputPrefixType, int i11, AbstractC22883f abstractC22883f) {
            this.f35775a = obj;
            this.f35776b = Arrays.copyOf(bArr, bArr.length);
            this.f35777c = keyStatusType;
            this.f35778d = outputPrefixType;
            this.f35779e = i11;
            this.f35780f = abstractC22883f;
        }

        /* renamed from: a */
        public final byte[] m41973a() {
            byte[] bArr = this.f35776b;
            if (bArr == null) {
                return null;
            }
            return Arrays.copyOf(bArr, bArr.length);
        }

        /* renamed from: b */
        public AbstractC22883f m41974b() {
            return this.f35780f;
        }

        /* renamed from: c */
        public int m41975c() {
            return this.f35779e;
        }

        /* renamed from: d */
        public OutputPrefixType m41976d() {
            return this.f35778d;
        }

        /* renamed from: e */
        public AbstractC22894q m41977e() {
            return this.f35780f.mo50780c();
        }

        /* renamed from: f */
        public Object m41978f() {
            return this.f35775a;
        }

        /* renamed from: g */
        public KeyStatusType m41979g() {
            return this.f35777c;
        }
    }

    /* renamed from: com.google.crypto.tink.c$d */
    public static class d implements Comparable {

        /* renamed from: a */
        public final byte[] f35781a;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            byte[] bArr = this.f35781a;
            int length = bArr.length;
            byte[] bArr2 = dVar.f35781a;
            if (length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
            int i11 = 0;
            while (true) {
                byte[] bArr3 = this.f35781a;
                if (i11 >= bArr3.length) {
                    return 0;
                }
                byte b11 = bArr3[i11];
                byte b12 = dVar.f35781a[i11];
                if (b11 != b12) {
                    return b11 - b12;
                }
                i11++;
            }
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return Arrays.equals(this.f35781a, ((d) obj).f35781a);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f35781a);
        }

        public String toString() {
            return AbstractC17665k.m57566b(this.f35781a);
        }

        public d(byte[] bArr) {
            this.f35781a = Arrays.copyOf(bArr, bArr.length);
        }
    }

    /* renamed from: b */
    public static c m41959b(Object obj, C11817a.c cVar, ConcurrentMap concurrentMap) {
        Integer numValueOf = Integer.valueOf(cVar.m42041N());
        if (cVar.m42042O() == OutputPrefixType.RAW) {
            numValueOf = null;
        }
        c cVar2 = new c(obj, AbstractC22880c.m72521a(cVar), cVar.m42043P(), cVar.m42042O(), cVar.m42041N(), C14132h.m50024a().m50026c(C14136l.m50038b(cVar.m42040M().m42007N(), cVar.m42040M().m42008O(), cVar.m42040M().m42006M(), cVar.m42042O(), numValueOf), AbstractC22882e.m72522a()));
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar2);
        d dVar = new d(cVar2.m41973a());
        List list = (List) concurrentMap.put(dVar, Collections.unmodifiableList(arrayList));
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(list);
            arrayList2.add(cVar2);
            concurrentMap.put(dVar, Collections.unmodifiableList(arrayList2));
        }
        return cVar2;
    }

    /* renamed from: j */
    public static b m41960j(Class cls) {
        return new b(cls);
    }

    /* renamed from: c */
    public Collection m41961c() {
        return this.f35766a.values();
    }

    /* renamed from: d */
    public C15029a m41962d() {
        return this.f35769d;
    }

    /* renamed from: e */
    public c m41963e() {
        return this.f35767b;
    }

    /* renamed from: f */
    public List m41964f(byte[] bArr) {
        List list = (List) this.f35766a.get(new d(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    /* renamed from: g */
    public Class m41965g() {
        return this.f35768c;
    }

    /* renamed from: h */
    public List m41966h() {
        return m41964f(AbstractC22880c.f67793a);
    }

    /* renamed from: i */
    public boolean m41967i() {
        return !this.f35769d.m52510b().isEmpty();
    }

    public C11781c(ConcurrentMap concurrentMap, c cVar, C15029a c15029a, Class cls) {
        this.f35766a = concurrentMap;
        this.f35767b = cVar;
        this.f35768c = cls;
        this.f35769d = c15029a;
        this.f35770e = false;
    }
}
