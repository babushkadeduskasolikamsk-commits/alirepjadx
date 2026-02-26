package e40;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: e40.c */
/* loaded from: classes.dex */
public final class C14146c {

    /* renamed from: a */
    public final String f41831a;

    /* renamed from: b */
    public final Map f41832b;

    /* renamed from: e40.c$b */
    public static final class b {

        /* renamed from: a */
        public final String f41833a;

        /* renamed from: b */
        public Map f41834b = null;

        public b(String str) {
            this.f41833a = str;
        }

        /* renamed from: a */
        public C14146c m50076a() {
            return new C14146c(this.f41833a, this.f41834b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f41834b)));
        }

        /* renamed from: b */
        public b m50077b(Annotation annotation) {
            if (this.f41834b == null) {
                this.f41834b = new HashMap();
            }
            this.f41834b.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    /* renamed from: a */
    public static b m50072a(String str) {
        return new b(str);
    }

    /* renamed from: d */
    public static C14146c m50073d(String str) {
        return new C14146c(str, Collections.EMPTY_MAP);
    }

    /* renamed from: b */
    public String m50074b() {
        return this.f41831a;
    }

    /* renamed from: c */
    public Annotation m50075c(Class cls) {
        return (Annotation) this.f41832b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14146c)) {
            return false;
        }
        C14146c c14146c = (C14146c) obj;
        return this.f41831a.equals(c14146c.f41831a) && this.f41832b.equals(c14146c.f41832b);
    }

    public int hashCode() {
        return (this.f41831a.hashCode() * 31) + this.f41832b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f41831a + ", properties=" + this.f41832b.values() + "}";
    }

    public C14146c(String str, Map map) {
        this.f41831a = str;
        this.f41832b = map;
    }
}
