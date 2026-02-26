package h30;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p315j$.util.Objects;
import x20.AbstractC22894q;
import x20.C22887j;

/* renamed from: h30.c */
/* loaded from: classes5.dex */
public final class C15031c {

    /* renamed from: a */
    public final C15029a f44450a;

    /* renamed from: b */
    public final List f44451b;

    /* renamed from: c */
    public final Integer f44452c;

    /* renamed from: h30.c$b */
    public static final class b {

        /* renamed from: a */
        public ArrayList f44453a = new ArrayList();

        /* renamed from: b */
        public C15029a f44454b = C15029a.f44447b;

        /* renamed from: c */
        public Integer f44455c = null;

        /* renamed from: a */
        public b m52513a(C22887j c22887j, int i11, AbstractC22894q abstractC22894q) {
            ArrayList arrayList = this.f44453a;
            if (arrayList == null) {
                throw new IllegalStateException("addEntry cannot be called after build()");
            }
            arrayList.add(new c(c22887j, i11, abstractC22894q));
            return this;
        }

        /* renamed from: b */
        public C15031c m52514b() throws GeneralSecurityException {
            if (this.f44453a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            Integer num = this.f44455c;
            if (num != null && !m52515c(num.intValue())) {
                throw new GeneralSecurityException("primary key ID is not present in entries");
            }
            C15031c c15031c = new C15031c(this.f44454b, Collections.unmodifiableList(this.f44453a), this.f44455c);
            this.f44453a = null;
            return c15031c;
        }

        /* renamed from: c */
        public final boolean m52515c(int i11) {
            Iterator it = this.f44453a.iterator();
            while (it.hasNext()) {
                if (((c) it.next()).m52518a() == i11) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: d */
        public b m52516d(C15029a c15029a) {
            if (this.f44453a == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build()");
            }
            this.f44454b = c15029a;
            return this;
        }

        /* renamed from: e */
        public b m52517e(int i11) {
            if (this.f44453a == null) {
                throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
            }
            this.f44455c = Integer.valueOf(i11);
            return this;
        }
    }

    /* renamed from: h30.c$c */
    public static final class c {

        /* renamed from: a */
        public final C22887j f44456a;

        /* renamed from: b */
        public final int f44457b;

        /* renamed from: c */
        public final AbstractC22894q f44458c;

        /* renamed from: a */
        public int m52518a() {
            return this.f44457b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f44456a == cVar.f44456a && this.f44457b == cVar.f44457b && this.f44458c.equals(cVar.f44458c);
        }

        public int hashCode() {
            return Objects.hash(this.f44456a, Integer.valueOf(this.f44457b), Integer.valueOf(this.f44458c.hashCode()));
        }

        public String toString() {
            return String.format("(status=%s, keyId=%s, parameters='%s')", this.f44456a, Integer.valueOf(this.f44457b), this.f44458c);
        }

        public c(C22887j c22887j, int i11, AbstractC22894q abstractC22894q) {
            this.f44456a = c22887j;
            this.f44457b = i11;
            this.f44458c = abstractC22894q;
        }
    }

    /* renamed from: a */
    public static b m52512a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C15031c)) {
            return false;
        }
        C15031c c15031c = (C15031c) obj;
        return this.f44450a.equals(c15031c.f44450a) && this.f44451b.equals(c15031c.f44451b) && Objects.equals(this.f44452c, c15031c.f44452c);
    }

    public int hashCode() {
        return Objects.hash(this.f44450a, this.f44451b);
    }

    public String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.f44450a, this.f44451b, this.f44452c);
    }

    public C15031c(C15029a c15029a, List list, Integer num) {
        this.f44450a = c15029a;
        this.f44451b = list;
        this.f44452c = num;
    }
}
