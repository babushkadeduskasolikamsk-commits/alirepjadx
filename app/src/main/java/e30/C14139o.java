package e30;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import l30.C18849a;
import p315j$.util.Objects;
import x20.AbstractC22883f;
import x20.C22896s;

/* renamed from: e30.o */
/* loaded from: classes.dex */
public final class C14139o {

    /* renamed from: a */
    public final Map f41813a;

    /* renamed from: b */
    public final Map f41814b;

    /* renamed from: c */
    public final Map f41815c;

    /* renamed from: d */
    public final Map f41816d;

    /* renamed from: e30.o$c */
    public static class c {

        /* renamed from: a */
        public final Class f41821a;

        /* renamed from: b */
        public final C18849a f41822b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f41821a.equals(this.f41821a) && cVar.f41822b.equals(this.f41822b);
        }

        public int hashCode() {
            return Objects.hash(this.f41821a, this.f41822b);
        }

        public String toString() {
            return this.f41821a.getSimpleName() + ", object identifier: " + this.f41822b;
        }

        public c(Class cls, C18849a c18849a) {
            this.f41821a = cls;
            this.f41822b = c18849a;
        }
    }

    /* renamed from: e30.o$d */
    public static class d {

        /* renamed from: a */
        public final Class f41823a;

        /* renamed from: b */
        public final Class f41824b;

        public boolean equals(Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return dVar.f41823a.equals(this.f41823a) && dVar.f41824b.equals(this.f41824b);
        }

        public int hashCode() {
            return Objects.hash(this.f41823a, this.f41824b);
        }

        public String toString() {
            return this.f41823a.getSimpleName() + " with serialization type: " + this.f41824b.getSimpleName();
        }

        public d(Class cls, Class cls2) {
            this.f41823a = cls;
            this.f41824b = cls2;
        }
    }

    /* renamed from: e */
    public AbstractC22883f m50049e(InterfaceC14138n interfaceC14138n, C22896s c22896s) throws GeneralSecurityException {
        c cVar = new c(interfaceC14138n.getClass(), interfaceC14138n.mo50039a());
        if (this.f41814b.containsKey(cVar)) {
            return ((AbstractC14126b) this.f41814b.get(cVar)).mo50003d(interfaceC14138n, c22896s);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + cVar + " available");
    }

    public C14139o(b bVar) {
        this.f41813a = new HashMap(bVar.f41817a);
        this.f41814b = new HashMap(bVar.f41818b);
        this.f41815c = new HashMap(bVar.f41819c);
        this.f41816d = new HashMap(bVar.f41820d);
    }

    /* renamed from: e30.o$b */
    public static final class b {

        /* renamed from: a */
        public final Map f41817a;

        /* renamed from: b */
        public final Map f41818b;

        /* renamed from: c */
        public final Map f41819c;

        /* renamed from: d */
        public final Map f41820d;

        public b() {
            this.f41817a = new HashMap();
            this.f41818b = new HashMap();
            this.f41819c = new HashMap();
            this.f41820d = new HashMap();
        }

        /* renamed from: e */
        public C14139o m50054e() {
            return new C14139o(this);
        }

        /* renamed from: f */
        public b m50055f(AbstractC14126b abstractC14126b) throws GeneralSecurityException {
            c cVar = new c(abstractC14126b.m50002c(), abstractC14126b.m50001b());
            if (!this.f41818b.containsKey(cVar)) {
                this.f41818b.put(cVar, abstractC14126b);
                return this;
            }
            AbstractC14126b abstractC14126b2 = (AbstractC14126b) this.f41818b.get(cVar);
            if (abstractC14126b2.equals(abstractC14126b) && abstractC14126b.equals(abstractC14126b2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        /* renamed from: g */
        public b m50056g(AbstractC14127c abstractC14127c) throws GeneralSecurityException {
            d dVar = new d(abstractC14127c.m50006b(), abstractC14127c.m50007c());
            if (!this.f41817a.containsKey(dVar)) {
                this.f41817a.put(dVar, abstractC14127c);
                return this;
            }
            AbstractC14127c abstractC14127c2 = (AbstractC14127c) this.f41817a.get(dVar);
            if (abstractC14127c2.equals(abstractC14127c) && abstractC14127c.equals(abstractC14127c2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        /* renamed from: h */
        public b m50057h(AbstractC14133i abstractC14133i) throws GeneralSecurityException {
            c cVar = new c(abstractC14133i.m50033c(), abstractC14133i.m50032b());
            if (!this.f41820d.containsKey(cVar)) {
                this.f41820d.put(cVar, abstractC14133i);
                return this;
            }
            AbstractC14133i abstractC14133i2 = (AbstractC14133i) this.f41820d.get(cVar);
            if (abstractC14133i2.equals(abstractC14133i) && abstractC14133i.equals(abstractC14133i2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        /* renamed from: i */
        public b m50058i(AbstractC14134j abstractC14134j) throws GeneralSecurityException {
            d dVar = new d(abstractC14134j.m50035b(), abstractC14134j.m50036c());
            if (!this.f41819c.containsKey(dVar)) {
                this.f41819c.put(dVar, abstractC14134j);
                return this;
            }
            AbstractC14134j abstractC14134j2 = (AbstractC14134j) this.f41819c.get(dVar);
            if (abstractC14134j2.equals(abstractC14134j) && abstractC14134j.equals(abstractC14134j2)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public b(C14139o c14139o) {
            this.f41817a = new HashMap(c14139o.f41813a);
            this.f41818b = new HashMap(c14139o.f41814b);
            this.f41819c = new HashMap(c14139o.f41815c);
            this.f41820d = new HashMap(c14139o.f41816d);
        }
    }
}
