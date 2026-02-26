package h30;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: h30.a */
/* loaded from: classes.dex */
public final class C15029a {

    /* renamed from: b */
    public static final C15029a f44447b = m52509a().m52511a();

    /* renamed from: a */
    public final Map f44448a;

    /* renamed from: h30.a$b */
    public static final class b {

        /* renamed from: a */
        public HashMap f44449a = new HashMap();

        /* renamed from: a */
        public C15029a m52511a() {
            if (this.f44449a == null) {
                throw new IllegalStateException("cannot call build() twice");
            }
            C15029a c15029a = new C15029a(Collections.unmodifiableMap(this.f44449a));
            this.f44449a = null;
            return c15029a;
        }
    }

    /* renamed from: a */
    public static b m52509a() {
        return new b();
    }

    /* renamed from: b */
    public Map m52510b() {
        return this.f44448a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C15029a) {
            return this.f44448a.equals(((C15029a) obj).f44448a);
        }
        return false;
    }

    public int hashCode() {
        return this.f44448a.hashCode();
    }

    public String toString() {
        return this.f44448a.toString();
    }

    public C15029a(Map map) {
        this.f44448a = map;
    }
}
